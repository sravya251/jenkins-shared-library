def call(String status) {
    stage('Slack Notification') {
        slackSend(
            channel: '#ci-cd',
            color: status == 'SUCCESS' ? 'good' : 'danger',
            message: "Build ${status}: Job ${env.JOB_NAME} #${env.BUILD_NUMBER}"
        )
    }
}
