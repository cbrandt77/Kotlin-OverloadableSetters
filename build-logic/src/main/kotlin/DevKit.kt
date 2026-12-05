import org.jetbrains.kotlin.compiler.plugin.devkit.DevKitPropertiesDsl

fun DevKitPropertiesDsl<*>.configure() {
    cliVersions("2.2.20")
    ideaVersions("252")
}
