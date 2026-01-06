@Library('shared-lib') _

pipeline {
    agent any

    stages {
        stage('CI Pipeline') {
            steps {
                script {
                    buildStage()
                    testStage()
                    sonarScan()
                    // dockerBuild('sample-app')
                    // pushToRegistry('sample-app', 'docker.io/username')
                }
            }
        }
    }

    post {
        success {
            notifySlack('SUCCESS')
        }
        failure {
            notifySlack('FAILURE')
        }
    }
}
