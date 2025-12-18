FROM jenkins/jenkins:lts

USER root

# Install required plugins
RUN jenkins-plugin-cli --plugins \
    cloudbees-folder \
    configuration-as-code \
    credentials \
    github \
    instance-identity \
    job-dsl \
    script-security \
    structs \
    role-strategy \
    ws-cleanup

USER jenkins

# Skip initial setup wizard
ENV JAVA_OPTS="-Djenkins.install.runSetupWizard=false"

# Set environment variable for JCasC
ENV CASC_JENKINS_CONFIG=/usr/share/jenkins/ref/my_marvin.yml

# Copy configuration files to ref directory (they'll be copied to JENKINS_HOME on startup)
COPY --chown=jenkins:jenkins my_marvin.yml /usr/share/jenkins/ref/my_marvin.yml
COPY --chown=jenkins:jenkins job_dsl.groovy /usr/share/jenkins/ref/job_dsl.groovy