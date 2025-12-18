folder('Tools') {
    displayName('Tools')
    description('Folder for miscellaneous tools.')
}
 
job('Tools/clone-repository') {
    parameters {
        stringParam('GIT_REPOSITORY_URL', '', 'Git URL of the repository to clone')
    }
    wrappers {
        preBuildCleanup()
    }
    steps {
        shell('git clone $GIT_REPOSITORY_URL')
    }
    concurrentBuild(false)
}
 
job('Tools/SEED') {
    parameters {
        stringParam('GITHUB_NAME', '', 'GitHub repository owner/repo_name (e.g.: "EpitechIT31000/chocolatine")')
        stringParam('DISPLAY_NAME', '', 'Display name for the job')
    }
    wrappers {
        preBuildCleanup()
    }
    steps {
        dsl {
            text("""
job("\${DISPLAY_NAME}") {
    scm {
        git {
            remote {
                url("https://github.com/\${GITHUB_NAME}.git")
            }
            branch('main')
        }
    }
    wrappers {
        preBuildCleanup()
    }
    steps {
        shell('make fclean')
        shell('make')
        shell('make tests_run')
        shell('make clean')
    }
    properties {
        githubProjectUrl("https://github.com/\${GITHUB_NAME}")
    }
    triggers {
        scm('* * * * *')
    }
    concurrentBuild(false)
}
""")
        }
    }
    concurrentBuild(false)
}