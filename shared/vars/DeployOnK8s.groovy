def call(String imageName, String imageTag = 'latest', String containerName = 'demo-app', String portMapping = '8080:8080') {
    def fullImageName = "${imageName}:${imageTag}"

    sh """
      docker pull ${fullImageName}
      docker stop ${containerName} || true
      docker rm ${containerName} || true
      docker run -d --name ${containerName} -p ${portMapping} ${fullImageName}
    """
}
