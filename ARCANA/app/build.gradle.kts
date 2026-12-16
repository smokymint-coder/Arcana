plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.arcana.grimoire"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.arcana.grimoire"
        minSdk = 29
        targetSdk = 35
        versionCode = 3
        versionName = "0.4.0"
        manifestPlaceholders["huaweiAppId"] = (project.findProperty("HUAWEI_APP_ID") as String?) ?: "YOUR_HUAWEI_APP_ID"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    buildFeatures { compose = true }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("com.huawei.hms:health:6.11.0.303")
    debugImplementation("androidx.compose.ui:ui-tooling")
}
