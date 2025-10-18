package org.cicd.library

class ValidationUtils {
    
    static void validateEnvironment(steps, environment) {
        if (environment != 'main' && environment != 'dev') {
            steps.error("Invalid environment: ${environment}. Must be 'main' or 'dev'")
        }
    }
    
    static String getPortForEnvironment(steps, environment) {
        switch(environment) {
            case 'main':
                return '3000'
            case 'dev':
                return '3001'
            default:
                steps.error("Unknown environment: ${environment}")
        }
    }
    
    static String getImageNameForEnvironment(steps, environment, dockerhubRepo) {
        switch(environment) {
            case 'main':
                return "${dockerhubRepo}/cicd-lab-main:v1.0"
            case 'dev':
                return "${dockerhubRepo}/cicd-lab-dev:v1.0"
            default:
                steps.error("Unknown environment: ${environment}")
        }
    }
}
