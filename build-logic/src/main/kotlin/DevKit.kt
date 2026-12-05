import org.jetbrains.kotlin.compiler.plugin.devkit.DevKitPropertiesDsl

fun DevKitPropertiesDsl<*>.configure() {
    cliVersions("2.2.0")
    ideaVersions("251")
}
