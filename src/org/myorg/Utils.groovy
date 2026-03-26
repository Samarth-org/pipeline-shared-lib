package org.myorg

class Utils implements Serializable {

    static String getBranchType(String branchName) {
        if (branchName == 'main' || branchName == 'master') return 'production'
        if (branchName == 'develop')                        return 'staging'
        if (branchName.startsWith('feature/'))              return 'feature'
        if (branchName.startsWith('hotfix/'))               return 'hotfix'
        return 'other'
    }

    static boolean shouldDeploy(String branchType) {
        return branchType in ['production', 'staging']
    }

    static String getDockerTag(String branchName, String buildNumber) {
        def sanitized = branchName.replaceAll('[^a-zA-Z0-9._-]', '-')
        return "${sanitized}-${buildNumber}"
    }
}