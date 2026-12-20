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

        stage("build docker") {
            agent {
                docker 'gcr.io/kaniko-project/executor:v1.19.2-debug'
            }
            steps {
                sh '/kaniko/executor'
            }
        }

        stage("deploy") {
            steps {
                echo "deploy"
            }
        }
    }
}