# Jenkins Shared Library for CI/CD Project

This library provides reusable functions for Docker-based CI/CD pipelines.

## Usage

In your Jenkinsfile:
```groovy
@Library('jenkins-shared-library') _

pipeline {
    agent any
    
    stages {
        stage('Deploy') {
            steps {
                script {
                    deployDocker(
                        containerName: 'myapp',
                        port: '3000',
                        imageName: 'myimage:v1.0'
                    )
                }
            }
        }
    }
}
```

## Classes

- **DockerUtils**: Docker build, push, login operations
- **DeploymentUtils**: Container start, stop, verify operations
- **ValidationUtils**: Environment and parameter validation
