pipeline {
    agent any

    tools {
        maven 'M3'   // Configura Maven así en Jenkins (Global Tool Configuration)
        jdk 'JDK17'  // Configura JDK 17 así en Jenkins
    }

    environment {
        API_BASE_URL = "https://reqres.in/api"
        API_KEY      = "reqres-free-v1"
    }

    stages {
        stage('Checkout') {
            steps {
                // Reemplaza por tu repo real
                git branch: 'main', url: 'https://github.com/RobertoRivasL/Pruebas-automatizadas-de-API-REST-con-REST-Assured.git'
            }
        }

        stage('Build & Test') {
            steps {
                sh 'mvn -v'
                sh 'mvn clean test -Pci -Dapi.baseUrl=$API_BASE_URL -Dapi.key=$API_KEY'
            }
        }

        stage('Reports') {
            steps {
                junit '**/target/surefire-reports/*.xml'
                publishHTML(target: [
                    allowMissing: false,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'target/surefire-reports-html',
                    reportFiles: 'index.html',
                    reportName: 'Reporte HTML de Pruebas'
                ])
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'target/surefire-reports/**, target/surefire-reports-html/**', allowEmptyArchive: true
        }
    }
}