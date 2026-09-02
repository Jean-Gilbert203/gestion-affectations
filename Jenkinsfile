pipeline {
    agent any

    tools {
        maven 'Maven3' 
        jdk 'JDK21'
    }

    options {
        timestamps() 
        buildDiscarder(logRotator(numToKeepStr: '10')) 
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Récupération du code source depuis GitHub...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'mvn -B clean compile'
            }
        }

        stage('Tests unitaires') {
            steps {
                bat 'mvn -B test'
            }
            post {
                always { 
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                // Crée le fichier .war
                bat 'mvn -B package -DskipTests'
            }
        }

        stage('Archivage') {
            steps {
                // Conserve le .war pour le téléchargement
                archiveArtifacts artifacts: 'target/*.war', fingerprint: true
            }
        }
    }

    post {
        success {
            echo 'Pipeline réussi : Build + Tests + Package OK.'
        }
        failure {
            echo 'Pipeline en échec : vérifiez les logs et le rapport de tests.'
        }
    }
}