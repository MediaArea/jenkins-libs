#!/usr/bin/groovy

/*
updateOBSProject - update sources on OBS
 arguments:
  - project: OBS project name
  - src: sources directory path
*/

def call(project, src) {
    withEnv(["project=${project}", "src=${src}"]) {
        retry(5) {
            sh '''
                rm -rf ${project}

                osc checkout ${project}

                rm -rf ${project}/*

                cp -a ${src}/* ${project}

                osc addremove ${project}/*
                osc commit -n ${project}
            '''
        }
    }
}
