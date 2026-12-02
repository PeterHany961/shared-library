def call() {
    dir('DemoApp') {
        sh 'mvn clean package'
    }
}
