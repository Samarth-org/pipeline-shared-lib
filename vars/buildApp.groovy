def call(Map config = [:]) {
    def nodeVersion = config.nodeVersion ?: '18'
    def buildDir    = config.buildDir    ?: '.'

    echo "=== buildApp: node${nodeVersion}, dir=${buildDir} ==="

    sh """
        cd ${buildDir}
        node --version
        npm --version
        npm ci
        npm run build --if-present
    """

    if (config.archive) {
        archiveArtifacts artifacts: "${buildDir}/dist/**", allowEmptyArchive: true
    }
}