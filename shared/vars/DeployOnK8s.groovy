def call(String imageName, String tag, String containerName, String ports) {
    container('docker') {
        sh """
            docker pull ${imageName}:${tag}
            docker rm -f ${containerName} || true
            docker run -d --name ${containerName} -p ${ports} ${imageName}:${tag}
        """
    }
}
