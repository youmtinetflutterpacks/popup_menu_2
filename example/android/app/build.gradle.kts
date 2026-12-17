import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.application")
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.example.popup_menu_2_example"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    defaultConfig {
        applicationId = "com.example.popup_menu_2_example"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
    }
}

// AGP 9 dropped outputFileName, so copy APKs to popup-menu-2-<variant>-<arch>.apk after assembling.
androidComponents {
    onVariants { variant ->
        val name = variant.name
        val cap = name.replaceFirstChar { it.uppercase() }
        val rename = tasks.register<Copy>("renameApk$cap") {
            from(variant.artifacts.get(com.android.build.api.artifact.SingleArtifact.APK))
            include("*.apk")
            into(layout.buildDirectory.dir("outputs/renamed-apk/$name"))
            rename { file ->
                val arch = file.removePrefix("app-").removeSuffix("-$name.apk").removeSuffix(".apk")
                    .takeIf { it != name && it.isNotEmpty() } ?: "universal"
                "popup-menu-2-$name-$arch.apk"
            }
        }
        tasks.matching { it.name == "assemble$cap" }.configureEach { finalizedBy(rename) }
    }
}

flutter {
    source = "../.."
}
