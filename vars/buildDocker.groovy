def call(String imageName) {
    node {
        stage('Build Docker Image') {
            sh "docker build -t ${imageName} ."
            echo "✓ Image built: ${imageName}"
        }
    }
}
