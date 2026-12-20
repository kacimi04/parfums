pipeline {
    agent none
    environment {
    REGISTRY_CREDS = credentials('gitlab-registry')
}

    stages {
        stage("build") {
            agent {
                docker {
                    image 'maven:3.9.9-eclipse-temurin-21'
                }
            }
            steps {
                sh '''
                    mvn clean package
                '''
            }
        }

        stage('Build Docker') {
            agent {
                docker {
                    image 'gcr.io/kaniko-project/executor:v1.19.2-debug'
                    args '--entrypoint= -u 0:0 '
                }
            }
            steps {
                sh '''
                echo "Branch: $BRANCH_NAME"
                echo "Build: $BUILD_NUMBER"

                REVISION="${BRANCH_NAME}-${BUILD_NUMBER}"

                echo "Jenkins revision: [$REVISION]"
                AUTH=$(printf '%s' "$REGISTRY_CREDS" | base64 | tr -d '\n')
                sed "s|xxxxxxxxxxxxxxx|${AUTH}|g" \
                  config.json > /kaniko/.docker/config.json
                    /kaniko/executor \
                     --context "$WORKSPACE" \
                     --dockerfile "$WORKSPACE/Dockerfile" \
                 --build-arg "REVISION=$REVISION" \
                 --destination "registry.gitlab.com/namespace/parfums:$REVISION"
'''
            }
        }

        stage("deploy") {
            steps {
                echo "deploy"
            }
        }
    }
}