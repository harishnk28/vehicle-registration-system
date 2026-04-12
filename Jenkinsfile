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
                sh 'mvn clean install'
            }
        }

    }
}