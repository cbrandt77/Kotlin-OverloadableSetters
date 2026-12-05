import org.jetbrains.kotlin.compiler.plugin.devkit.BetaAndRc
import org.jetbrains.kotlin.compiler.plugin.devkit.DevKitPropertiesDsl
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

fun DevKitPropertiesDsl<*>.configure() {
    cliVersions("2.2.20", "2.3.0", betaAndRc = BetaAndRc.NONE)
    ideaVersions("252", 253)
}
