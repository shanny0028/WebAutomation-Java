pipeline {
    agent any

    tools {
        maven 'Maven'   // must match the Maven installation name in Jenkins → Global Tool Configuration
        jdk   'JDK17'   // must match the JDK installation name in Jenkins → Global Tool Configuration
    }

    environment {
        // Base Maven command; tags are appended dynamically below
        MVN_OPTS = '-B -Dsurefire.failIfNoSpecifiedTests=false'
    }

    triggers {
        // Weekdays at 08:00 – smoke run
        cron('0 8 * * 1-5')
        // Weekends at 08:00 – full run
        cron('0 8 * * 6,7')
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Determine Test Scope') {
            steps {
                script {
                    // day: 1=Sunday, 2=Monday … 7=Saturday  (Java Calendar convention)
                    def dayOfWeek = Calendar.getInstance().get(Calendar.DAY_OF_WEEK)
                    def isWeekend = (dayOfWeek == Calendar.SATURDAY || dayOfWeek == Calendar.SUNDAY)

                    if (isWeekend) {
                        env.CUCUMBER_TAGS = '@test1 or @test12'
                        env.SUITE_LABEL   = 'All Scenarios (Weekend)'
                    } else {
                        env.CUCUMBER_TAGS = '@smoke'
                        env.SUITE_LABEL   = 'Smoke Scenarios (Weekday)'
                    }

                    echo "Day of week index : ${dayOfWeek}"
                    echo "Running          : ${env.SUITE_LABEL}"
                    echo "Cucumber tags    : ${env.CUCUMBER_TAGS}"
                }
            }
        }

        stage('Run Tests') {
            steps {
                script {
                    sh """
                        mvn test \
                            ${MVN_OPTS} \
                            -Dcucumber.filter.tags="${env.CUCUMBER_TAGS}"
                    """
                }
            }
        }

        stage('Publish Reports') {
            steps {
                // Cucumber HTML report (requires 'Cucumber Reports' Jenkins plugin)
                cucumber buildStatus: 'UNSTABLE',
                         fileIncludePattern: 'TestReports/Json/cucumber.json',
                         jsonReportDirectory: 'TestReports/Json'

                // JUnit XML results (built-in Jenkins publisher)
                junit 'TestReports/Junit/cucumber.xml'
            }
        }
    }

    post {
        always {
            // Archive raw reports for download from the build page
            archiveArtifacts artifacts: 'TestReports/**/*', allowEmptyArchive: true
        }
        success {
            echo "Build PASSED – ${env.SUITE_LABEL}"
        }
        failure {
            echo "Build FAILED – ${env.SUITE_LABEL}"
            // Uncomment and configure to send email on failure:
            // mail to: 'team@example.com',
            //      subject: "FAILED: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
            //      body: "Suite: ${env.SUITE_LABEL}\nCheck: ${env.BUILD_URL}"
        }
        unstable {
            echo "Build UNSTABLE (some tests failed) – ${env.SUITE_LABEL}"
        }
    }
}
