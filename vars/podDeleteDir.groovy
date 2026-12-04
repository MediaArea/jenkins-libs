#!/usr/bin/groovy

/*
podDeleteDir - remap subuid and subgid files then delete the current directory
*/

def call() {
    withEnv(["POD_DELETE_DIR_PATH=${pwd()}"]) {
        sh '''
            if [ -f /run/.containerenv ] || [ -n "${container:-}" ]; then
                chown -R 0:0 "$POD_DELETE_DIR_PATH"
            else
                podman unshare chown -R 0:0 "$POD_DELETE_DIR_PATH"
            fi
        '''
    }
    deleteDir()
}
