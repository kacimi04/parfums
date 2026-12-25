pipeline {
    agent none

    environment {
        IMAGE_NAME = 'registry.gitlab.com/kacimi04hamza/prfums'
        REVISION = "${env.BRANCH_NAME}-${env.BUILD_NUMBER}"
        CHART_VERSION = "1.0.${env.BUILD_NUMBER}-${env.BRANCH_NAME}"
    }

    stages {
        stage('Build') {
            agent {
                docker {
                    image 'maven:3.9.9-eclipse-temurin-21'
                }
            }
            steps {
                echo "Building version: ${env.REVISION}"
                sh '''
                    mvn -B clean package -Drevision="$REVISION"
                '''
            }
        }

        stage('Build Docker') {
            agent {
                docker {
                    image 'gcr.io/kaniko-project/executor:v1.19.2-debug'
                    args '--entrypoint= -u 0:0'
                }
            }
            environment {
                REGISTRY_CREDS = credentials('gitlab-registry')
            }
            steps {
                sh '''
                    echo "Branch: $BRANCH_NAME"
                    echo "Build: $BUILD_NUMBER"
                    echo "Revision: $REVISION"

                    set +x
                    umask 077

                    test -n "$REGISTRY_CREDS_USR"
                    test -n "$REGISTRY_CREDS_PSW"

                    AUTH=$(printf '%s:%s' \
                        "$REGISTRY_CREDS_USR" \
                        "$REGISTRY_CREDS_PSW" \
                        | base64 | tr -d '\\n')

                    mkdir -p /kaniko/.docker

                    trap 'rm -f /kaniko/.docker/config.json' EXIT

                    sed "s|xxxxxxxxxxxxxxx|${AUTH}|g" \
                        "$WORKSPACE/config.json" \
                        > /kaniko/.docker/config.json

                    export DOCKER_CONFIG=/kaniko/.docker
                    cat /kaniko/.docker/config.json
                    /kaniko/executor \
                        --context "$WORKSPACE" \
                        --dockerfile "$WORKSPACE/Dockerfile" \
                        --build-arg "REVISION=$REVISION" \
                        --destination "$IMAGE_NAME:$REVISION"
                '''
            }
        }

        stage('helm build') {
            agent {
                docker {
                    image 'alpine/helm:3.14.4'
                    args '--entrypoint= -u 0:0'
                }
            }
            steps {
                sh '''
                    mkdir -p ./packages
                    helm package ./kubernetes/parfums --version "$CHART_VERSION" --destination ./packages
                    ls ./packages
                '''
            }
        }

        stage('helm publish') {
            agent {
                docker {
                    image 'curlimages/curl:8.10.1'
                    args '--entrypoint='
                }
            }
            environment {
                CI_JOB_TOKEN = credentials('gitlab-ci-token')
                CI_API_V4_URL = 'https://gitlab.com/api/v4'
                CI_PROJECT_ID = '90539902'
            }
            steps {
                sh '''
            set -eu
            set +x

            chart_file="packages/parfums-${CHART_VERSION}.tgz"

            test -f "$chart_file"

            echo "Publishing: $chart_file"
            echo "${CI_JOB_TOKEN_USR}:${CI_JOB_TOKEN_PSW}"
            HTTP_STATUS=$(curl --silent --show-error \
                --request POST \
                --user "${CI_JOB_TOKEN_USR}:${CI_JOB_TOKEN_PSW}" \
                --form "chart=@${chart_file}" \
                --output response.json \
                --write-out '%{http_code}' \
                "${CI_API_V4_URL}/projects/${CI_PROJECT_ID}/packages/helm/api/stable/charts")

            cat response.json
            echo "HTTP Status: $HTTP_STATUS"

            case "$HTTP_STATUS" in
                2*) echo "Helm chart published successfully" ;;
                *) exit 1 ;;
            esac
        '''
            }
        }

    stage('helm-deploy') {
    agent {
    docker {
    image 'alpine/helm:3.14.4'
    args '--entrypoint='
}
}

    environment {
    CI_JOB_TOKEN = credentials('gitlab-ci-token')
    CI_API_V4_URL = 'https://gitlab.com/api/v4'
    CI_PROJECT_ID = '90539902'
    NAMESPACE = 'parfums-dev'
    KUBECONFIG = credentials('KUBECONFIG')
}

    steps {
    sh '''
            set -eu
            set +x
            umask 077

            HELM_TEMP=$(mktemp -d)

            export HELM_CONFIG_HOME="$HELM_TEMP/config"
            export HELM_CACHE_HOME="$HELM_TEMP/cache"
            export HELM_DATA_HOME="$HELM_TEMP/data"

            trap 'rm -rf "$HELM_TEMP"' EXIT

            printf '%s' "$CI_JOB_TOKEN_PSW" | helm repo add parfums-repo \
                "${CI_API_V4_URL}/projects/${CI_PROJECT_ID}/packages/helm/stable" \
                --username "$CI_JOB_TOKEN_USR" \
                --password-stdin

            helm repo update

            helm repo list

            helm upgrade --install parfums parfums-repo/parfums \
                --version "$CHART_VERSION" \
                --set-string image.repository="$IMAGE_NAME" \
                --set-string image.tag="$REVISION" \
                --kubeconfig "$KUBECONFIG" \
                --namespace "$NAMESPACE" \
                --kube-tls-server-name localhost  \
                --create-namespace \
                --wait \
                --timeout 5m
        '''
}
}
    }
}