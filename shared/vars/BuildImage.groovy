def call(String imageName, String tag, String credsId) {
    container('docker') {
        withCredentials([usernamePassword(credentialsId: credsId, usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
            dir('DemoApp') {
                sh """
                    echo "\$DOCKER_PASS" | docker login -u "\$DOCKER_USER" --password-stdin
                    docker build -t ${imageName}:${tag} -t ${imageName}:latest .
                    docker push ${imageName}:${tag}
                    docker push ${imageName}:latest
                """
            }
        }
    }
}
