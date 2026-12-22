#!/usr/bin/groovy

/*
pushVersionUpgrade - push branch with version upgrade
 arguments:
  - repo: github repository to push branch to
  - credentials: jenkins credentials id of repository
  - path: path of local repository
  - version: new version
*/

def call(repo, credentials, path, version) {
    withEnv(["path_arg=${path}", "version_arg=${version}", "repo_arg=${repo}"]) {
        withCredentials([usernamePassword(credentialsId: credentials, usernameVariable: 'user', passwordVariable: 'pass')]) {
            sh '''
                pushd "${path_arg}"
                    git checkout -b "preparing-v${version_arg}"
                    git commit --allow-empty -a -m "Preparing v${version_arg}"
                    git push -f "https://${user}:${pass}@github.com/${repo_arg}" "preparing-v${version_arg}"
                popd
            '''
        }
    }
}
