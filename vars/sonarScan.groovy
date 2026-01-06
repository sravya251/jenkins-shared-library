def call() {
    stage('SonarQube Scan') {
        withSonarQubeEnv('sonarqube') {
            sh 'mvn sonar:sonar'
        }
    }
}
