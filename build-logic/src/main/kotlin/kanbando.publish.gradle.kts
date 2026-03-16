/**
 * Convention plugin for Maven publishing.
 * - Always publishes to mavenLocal (for local dev)
 * - Publishes to GitHub Packages when GITHUB_TOKEN env var is set (CI)
 * - Maven Central publishing deferred to future
 */
plugins {
    `maven-publish`
}

publishing {
    repositories {
        mavenLocal()

        val githubToken = System.getenv("GITHUB_TOKEN")
        if (githubToken != null) {
            maven {
                name = "GitHubPackages"
                url = uri("https://maven.pkg.github.com/kanbando/${project.name}")
                credentials {
                    username = System.getenv("GITHUB_ACTOR") ?: ""
                    password = githubToken
                }
            }
        }
    }
}
