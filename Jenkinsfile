pipeline {
    agent any

    environment {
        MAVEN_HOME = tool name: 'Maven 3.9', type: 'maven'
        JAVA_HOME = tool name: 'JDK 17', type: 'jdk'
    }

    stages {
        stage('Checkout') {
            steps {
                // Pull code from GitHub using PAT credentials
                git branch: 'main', 
                    url: 'https://github.com/PachipalaRuchitha05/SauceDemoAutomationpipeline.git', 
                    credentialsId: 'github-pat'
            }
        }

        stage('Build') {
            steps {
                bat "\"${MAVEN_HOME}\\bin\\mvn\" clean compile"
            }
        }

        stage('Test') {
            steps {
                bat "\"${MAVEN_HOME}\\bin\\mvn\" test"
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                bat "\"${MAVEN_HOME}\\bin\\mvn\" package"
            }
        }

        stage('Deploy') {
            steps {
                echo "Deploying application... (Add your deploy steps here)"
            }
        }
    }

    post {
        success {
            echo 'Pipeline completed successfully!'
        }
        failure {
            echo 'Pipeline failed!'
        }
    }
}
