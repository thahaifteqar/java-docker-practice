pipeline {
    agent any

    options {
        disableConcurrentBuilds()
    }

    triggers {
        pollSCM('H/5 * * * *')
    }

    environment {
        DOCKER_IMAGE = 'thahaifteqar/jenkins-java-app'
        DOCKER_CONTEXT = 'desktop-linux'
        PATH = "${env.HOME}/.docker/bin:${env.PATH}"
    }

    stages {
        stage('Build Docker Image') {
            steps {
                sh 'docker build -t "$DOCKER_IMAGE:$BUILD_NUMBER" .'
            }
        }

        stage('Smoke Test') {
            steps {
                sh '''
                    output=$(docker run --rm "$DOCKER_IMAGE:$BUILD_NUMBER" 3)
                    echo "$output"
                    echo "$output" | grep -Fx 'Fine: Rs. 15'
                '''
            }
        }

        stage('Push Docker Image') {
            steps {
                sh '''
                    docker push "$DOCKER_IMAGE:$BUILD_NUMBER"
                    docker tag "$DOCKER_IMAGE:$BUILD_NUMBER" "$DOCKER_IMAGE:latest"
                    docker push "$DOCKER_IMAGE:latest"
                '''
            }
        }
    }
}
