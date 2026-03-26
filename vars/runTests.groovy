def call(Map config = [:]) {
    def testCmd     = config.testCmd     ?: 'npm test'
    def coverageDir = config.coverageDir ?: 'coverage'

    echo "=== runTests: ${testCmd} ==="

    try {
        sh "${testCmd}"
    } catch (err) {
        currentBuild.result = 'UNSTABLE'
        echo "Tests failed but continuing: ${err.message}"
    } finally {
        if (fileExists("${coverageDir}/lcov.info")) {
            publishHTML(target: [
                allowMissing: true,
                reportDir:    coverageDir,
                reportFiles:  'index.html',
                reportName:   'Coverage Report'
            ])
        }
    }
}