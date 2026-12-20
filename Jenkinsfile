pipeline {
    agent none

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
                    args '--entrypoint= -u 0:0'
                }
            }
            steps {
               sh '''
                export revision=$BRANCH_NAME-$BUILD_NUMBER
               '''
                sh '''
            /kaniko/executor \
                --context "$WORKSPACE" \
                --dockerfile "$WORKSPACE/Dockerfile" \
                --no-push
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