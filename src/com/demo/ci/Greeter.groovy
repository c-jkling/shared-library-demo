package com.demo.ci

class Greeter implements Serializable {
    def steps

    Greeter(steps) {
        this.steps = steps
    }

    String buildGreeting(String name, String environment) {
        String timestamp = new Date().format("yyyy-MM-dd HH:mm:ss", TimeZone.getTimeZone('UTC'))
        steps.echo "[Greeter] Generating greeting for target environment: ${environment}"
        return "Hello, ${name}! Welcome to CloudBees CI (Environment: ${environment.toUpperCase()} | UTC: ${timestamp})"
    }
}
