
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
plugins {
    // Standard Android Application Plugin
    alias(libs.plugins.android.application)
    // Standard Kotlin Android Plugin
    alias(libs.plugins.kotlin.android)
    // CRITICAL: Compose Compiler plugin for Kotlin 2.0+
    alias(libs.plugins.androidx.compose.compiler)
    // Optional: Kotlin Symbol Processing (KSP) if you are using libraries like Room or Hilt
    // alias(libs.plugins.google.ksp)
}

android {
    namespace = "com.example.caremate"
    // Keep 36 as requested, which requires AGP 8.13.0+
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.caremate"
        minSdk = 24 // Targetting Android 7.0 for broad compatibility
        targetSdk = 36 // Must match compileSdk
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    // ⭐ CONSOLIDATED AND CORRECT buildFeatures BLOCK
    buildFeatures {
        // Essential for older XML layouts
        viewBinding = true
        // Essential for Jetpack Compose
        compose = true
    }

    composeOptions {
        // This relies on the 'androidxComposeCompiler' version defined in libs.versions.toml
        kotlinCompilerExtensionVersion = libs.versions.androidxComposeCompiler.get()
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    // ⭐ CRITICAL FIX: ENABLE JAVA 8+ API DESUGARING
    compileOptions {
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlin {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_1_8)
        }
    }


    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {

    // ⭐ CRITICAL FIX: ADD DESUGARING LIBRARY
    coreLibraryDesugaring(libs.desugar.jdk.libs)

    // --- Core Android & Utility ---
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.splashscreen)

    // --- Jetpack Compose Dependencies ---
    implementation(libs.androidx.activity.compose)

    // Import Compose BOM to manage versions consistently.
    // If you need to pin specific versions (like composeUi), you must define them
    // in libs.versions.toml and NOT rely on the BOM for those specific libraries.
    implementation(platform(libs.androidx.compose.bom))

    // Core UI components - These must now use the 'composeUi' version ref in your TOML file.
    // The error "Version reference 'composeUi' is not used" is resolved
    // when the aliases for these libraries are updated in your TOML file
    // to include: version.ref = "composeUi"
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    // EXTENDED ICONS LIBRARY
    implementation(libs.androidx.material.icons.extended)

    // XML Material dependency (if still using XML views)
    implementation(libs.material)

    // ViewModel Integration
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose.android)

    // --- Navigation Components (Both XML/Fragment and Compose) ---
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
    implementation(libs.androidx.navigation.compose)

    // --- Coroutines ---
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.coroutines.android)

    // --- Third-Party/Other Modules ---
    implementation(libs.ads.mobile)

    // --- Debug/Testing ---
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // Standard JUNIT
    testImplementation(libs.junit)

    // Android Testing
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // Compose Testing BOM
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)

    // Trace Processor
    androidTestImplementation(libs.androidx.benchmark.traceprocessor.android)
}