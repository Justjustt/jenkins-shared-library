package org.cicd.library

class DeploymentUtils {
    
    static void stopContainerOnPort(steps, port) {
        steps.sh """
            CONTAINER_ID=\$(docker ps -q --filter "publish=${port}")
            if [ ! -z "\$CONTAINER_ID" ]; then
                echo "Stopping container on port ${port}..."
                docker stop \$CONTAINER_ID
                docker rm \$CONTAINER_ID
            else
                echo "No container running on port ${port}"
            fi
        """
    }
    
    static void runContainer(steps, containerName, port, imageName) {
        steps.sh """
            docker run -d \\
                --name ${containerName} \\
                --expose ${port} \\
                -p ${port}:3000 \\
                ${imageName}
        """
    }
    
    static void verifyDeployment(steps, containerName, port) {
        steps.sleep(time: 2, unit: 'SECONDS')
        steps.sh """
            echo "Verifying deployment on port ${port}..."
            docker ps | grep ${containerName}
            echo "✓ Deployment verified!"
        """
    }
}
