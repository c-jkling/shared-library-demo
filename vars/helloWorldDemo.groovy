import com.demo.ci.Greeter

def call(Map config = [:]) {
    String userName = config.get('name', 'Developer')
    String envName  = config.get('env', 'dev')

    // 1. Load a static file from the resources/ directory
    String banner = libraryResource('templates/banner.txt')

    // 2. Instantiate and call a helper class from the src/ directory
    def greeter = new Greeter(this)
    String formattedMessage = greeter.buildGreeting(userName, envName)

    // 3. Execute standard Jenkins pipeline steps
    echo banner
    echo formattedMessage
}
