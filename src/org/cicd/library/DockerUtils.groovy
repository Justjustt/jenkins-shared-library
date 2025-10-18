package org.cicd.library

class DockerUtils {
    
    static void loginToDockerHub(steps, credentialsId) {
        steps.withCredentials([steps.usernamePassword(credentialsId: credentialsId, usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
            steps.sh '''
                echo $DOCKER_PASS | docker login -u $DOCKER_USER --password-stdin
            '''
        }
    }
    
    static void logoutDockerHub(steps) {
        steps.sh 'docker logout'
    }
    
    static void buildImage(steps, imageName) {
        steps.echo "Building Docker image: ${imageName}"
        steps.sh "docker build -t ${imageName} ."
    }
    
    static void pushImage(steps, imageName, credentialsId) {
        steps.echo "Pushing image to Docker Hub: ${imageName}"
        loginToDockerHub(steps, credentialsId)
        steps.sh "docker push ${imageName}"
        logoutDockerHub(steps)
    }
}
