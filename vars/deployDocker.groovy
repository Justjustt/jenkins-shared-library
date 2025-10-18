def call(Map config) {
    node {
        stage('Deploy Docker Container') {
            sh """
                docker run -d \\
                    --name ${config.containerName} \\
                    --expose ${config.port} \\
                    -p ${config.port}:3000 \\
                    ${config.imageName}
            """
            echo "✓ Container deployed: ${config.containerName}"
        }
    }
}
