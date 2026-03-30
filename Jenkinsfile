pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                git 'https://github.com/harishnk28/vehicle-registration-system.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t vehicle-registration-system .'
            }
        }

        stage('Docker Run') {
            steps {
                sh 'docker run -d --name app-container -p 8080:8080 vehicle-registration-system'
            }
        }

        stage('Deploy') {
            steps {
                sh 'echo "Container deployed and running"'
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/*.xml'
        }
    }
}