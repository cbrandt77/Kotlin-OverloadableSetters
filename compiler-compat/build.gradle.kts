// Copyright (C) 2025 Zac Sweers
// SPDX-License-Identifier: Apache-2.0
plugins {
  id("devkit.compiler.library")
}

kotlin {
  compilerOptions {
    freeCompilerArgs.add("-Xcontext-parameters")
    freeCompilerArgs.add("-Xskip-metadata-version-check") // TODO remove after updating Kotlin version
  }

  sourceSets {
    commonMain {
      kotlin.setSrcDirs(listOf("src/main/kotlin"))
    }
  }
}

pluginDevKit {
  versionHierarchy {
    split("2.2.20-dev-7629", "FirValueParameterSymbol")
  }
}
