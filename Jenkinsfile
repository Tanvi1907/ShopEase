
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
