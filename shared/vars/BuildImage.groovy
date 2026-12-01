def call(String imageName, String imageTag = 'latest', String credentialsId = 'dockerhub-creds') {
    def fullImageName = "${imageName}:${imageTag}"

    sh "docker build -t ${fullImageName} ."

    withCredentials([usernamePassword(credentialsId: credentialsId, usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
        sh '''
          echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
        '''
        sh "docker push ${fullImageName}"
    }

    sh "docker rmi ${fullImageName} || true"
}
