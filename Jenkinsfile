pipeline {
    agent any

    tools {
        maven 'Maven'   // ✅ Uses Maven configured in Jenkins
    }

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

        stage('Docker Cleanup') {
            steps {
                sh '''
                docker rm -f app-container || true
                '''
            }
        }

        stage('Docker Run') {
            steps {
                // ⚠️ Use -it ONLY if console app, otherwise remove -it
                sh 'docker run -it --name app-container vehicle-registration-system'
            }
        }

        stage('Deploy') {
            steps {
                echo "Container deployed and running"
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/*.xml'
        }
    }
}