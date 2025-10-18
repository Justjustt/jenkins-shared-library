def call(String port) {
    node {
        stage('Cleanup Containers') {
            sh """
                CONTAINER_ID=\$(docker ps -q --filter "publish=${port}")
                if [ ! -z "\$CONTAINER_ID" ]; then
                    docker stop \$CONTAINER_ID
                    docker rm \$CONTAINER_ID
                    echo "✓ Cleaned up container on port ${port}"
                fi
            """
        }
    }
}
