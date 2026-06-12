import org.gradle.api.DefaultTask
import org.gradle.api.tasks.TaskAction

abstract class PrintInfoTask : DefaultTask() {

    @TaskAction
    fun printInfo() {
        println("======================================")
        println("Custom Gradle task: printInfo")
        println("Project: ${project.name}")
        println("Gradle: ${project.gradle.gradleVersion}")
        println("======================================")
    }
}
