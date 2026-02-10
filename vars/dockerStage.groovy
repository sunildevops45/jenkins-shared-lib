def call(String registry, String service, String tag) {
    withCredentials([
        usernamePassword(credentialsId: 'dockerhub-creds', usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')
    ]) {
        sh """
          echo "\$DOCKER_PASS" | docker login -u "\$DOCKER_USER" --password-stdin
          docker build -t ${registry}/${service}:${tag} .
          docker push ${registry}/${service}:${tag}
          docker logout
        """
    }
}
