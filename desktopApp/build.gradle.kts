import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.kotlin.jvm)
}

kotlin {
    dependencies {
        implementation(projects.shared)
        implementation(compose.desktop.currentOs)

        implementation(libs.koin.core)
        implementation(libs.kotlinx.coroutines.swing)
    }
}

compose.desktop {
    application {
        mainClass = "com.github.werechess.library.MainKt"

        nativeDistributions {
            targetFormats(
                // Windows
                TargetFormat.Exe, TargetFormat.Msi,
                // Linux
                TargetFormat.Deb, TargetFormat.Rpm
            )
            packageName = "com.github.werechess.library"
            packageVersion = "1.0.0"
        }
    }
}
