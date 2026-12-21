pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'ShopEase code checked out from GitHub'
            }
        }

        stage('Build Backend') {
            steps {
                sh 'cd app/backend && bash ./mvnw clean package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t shopease-backend:jenkins-test -f app/backend/Dockerfile app/backend'
            }
        }

        stage('Trivy Security Scan') {
            steps {
                sh 'trivy image --timeout 15m --scanners vuln --severity HIGH,CRITICAL --exit-code 1 shopease-backend:jenkins-test'
            }
        }
    }

    post {
        success {
            echo 'ShopEase Build Successful!'
        }
        failure {
            echo 'ShopEase Build Failed!'
        }
    }
}
