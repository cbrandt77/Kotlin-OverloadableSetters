package org.jetbrains.kotlin.compiler.plugin.template.runners

import org.jetbrains.kotlin.compiler.plugin.devkit.DISABLE_GENERATED_FIR_TAGS
import org.jetbrains.kotlin.compiler.plugin.devkit.runners.MultiVersionJsTest
import org.jetbrains.kotlin.compiler.plugin.template.services.configurePlugin

open class AbstractJsBoxTest : MultiVersionJsTest({
    configurePlugin()

    defaultDirectives {
        +DISABLE_GENERATED_FIR_TAGS
    }
})
