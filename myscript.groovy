pipeline {
    agent any

    stages {
        stage('Pull') {
            steps {
                git branch: 'main', url: 'https://github.com/tusharthorat260-dot/pipeline-setup-repo.git'
            }
        }

        stage('Test') {
            steps {
                echo 'Testing..'
            }
        }

        stage('Deploy') {
            steps {
                sh '''
                    cp /var/lib/jenkins/workspace/clone-job/index.html /var/www/html/
                '''
            }
        }
    }
}
