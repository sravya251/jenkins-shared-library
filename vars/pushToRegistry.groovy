def call(String imageName, String registry) {
    stage('Push Image') {
        sh """
        docker tag ${imageName}:${BUILD_NUMBER} ${registry}/${imageName}:${BUILD_NUMBER}
        docker push ${registry}/${imageName}:${BUILD_NUMBER}
        """
    }
}
