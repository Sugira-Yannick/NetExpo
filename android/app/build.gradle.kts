plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "app.protocolexplorer"
    compileSdk = 35

    defaultConfig {
        applicationId = "app.netexpo"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
        // Page d'accueil : le portail NetExpo embarqué dans l'APK (fonctionne hors ligne)
        buildConfigField("String", "START_URL", "\"https://appassets.androidplatform.net/assets/site/index.html\"")
    }

    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            // Signé avec la clé debug pour pouvoir l'installer directement.
            // Pour le Play Store, remplacer par votre propre keystore (voir README).
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

// Copie les pages HTML de la racine du dépôt dans les assets de l'application
val netexpoWeb = layout.buildDirectory.dir("generated/netexpo")
val copyNetexpoWeb = tasks.register<Copy>("copyNetexpoWeb") {
    from(rootProject.file("..")) { include("*.html") }
    into(netexpoWeb.map { it.dir("site") })
}
android.sourceSets.getByName("main").assets.srcDir(netexpoWeb)
tasks.named("preBuild") { dependsOn(copyNetexpoWeb) }

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-ktx:1.9.3")
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")
    implementation("androidx.webkit:webkit:1.12.1")
}
