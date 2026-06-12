import org.gradle.api.DefaultTask
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.TaskAction
import java.time.Instant
import java.util.Properties

abstract class GenerateBuildInfoTask : DefaultTask() {

    @get:Input
    val gitCommitHash = project.objects.property(String::class.java).convention("local-build")

    @get:OutputFile
    val outputFile = project.layout.buildDirectory.file("generated/build-passport.properties")

    @TaskAction
    fun generate() {
        val user = System.getenv("USERNAME") ?: System.getenv("USER") ?: "unknown"
        val props = Properties().apply {
            put("build.user", user)
            put("build.project", project.name)
            put("build.java.version", System.getProperty("java.version"))
            put("build.timestamp", Instant.now().toString())
            put("build.git.commit", gitCommitHash.get())
        }
        val file = outputFile.get().asFile
        file.parentFile.mkdirs()
        file.outputStream().use { props.store(it, "Build passport") }
    }
}
