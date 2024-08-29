plugins {
    alias(libs.plugins.androidApplication)
    id("com.google.dagger.hilt.android")
    // Firebase
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.learningandroid"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.learningandroid"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        dataBinding = true
        viewBinding = true
    }
}

dependencies {

    val lifecycleVersion = "2.7.0"
    //noinspection GradleDependency,UseTomlInstead
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:$lifecycleVersion")
    //noinspection GradleDependency,UseTomlInstead
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:$lifecycleVersion")
    //noinspection UseTomlInstead
    implementation("androidx.lifecycle:lifecycle-extensions:2.2.0")

    val roomVersion = "2.6.1"

    //noinspection UseTomlInstead
    implementation("androidx.room:room-runtime:$roomVersion")
    //noinspection UseTomlInstead
    annotationProcessor("androidx.room:room-compiler:$roomVersion")

    //noinspection UseTomlInstead
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    //noinspection UseTomlInstead
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
    //noinspection UseTomlInstead
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.2.0-alpha01")
    //noinspection UseTomlInstead
    implementation("com.github.bumptech.glide:glide:4.16.0")
    //noinspection UseTomlInstead
    annotationProcessor("com.github.bumptech.glide:compiler:4.16.0")

    // Paging Library
    val pagingVersion = "3.3.1"
    //noinspection GradleDependency,UseTomlInstead
    implementation("androidx.paging:paging-runtime:$pagingVersion")

    // RxJava3
    //noinspection GradleDependency,GradleDependency,UseTomlInstead
    implementation("androidx.paging:paging-rxjava3:$pagingVersion")
    //noinspection UseTomlInstead
    implementation("com.squareup.retrofit2:adapter-rxjava3:2.11.0")

    // Hilt Dagger
    //noinspection UseTomlInstead
    implementation("com.google.dagger:hilt-android:2.51.1")
    //noinspection UseTomlInstead
    annotationProcessor("com.google.dagger:hilt-compiler:2.51.1")

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    //noinspection UseTomlInstead
    implementation("androidx.viewpager2:viewpager2:1.1.0")

    // Work Manager
    val workVersion = "2.9.0"

    // (Java only)
    //noinspection GradleDependency,UseTomlInstead
    implementation("androidx.work:work-runtime:$workVersion")

    // Navigation
    val navVersion = "2.7.7"

    // Java language implementation
    //noinspection UseTomlInstead
    implementation("androidx.navigation:navigation-fragment:$navVersion")
    //noinspection UseTomlInstead
    implementation("androidx.navigation:navigation-ui:$navVersion")

    // Firebase
    //noinspection GradleDependency,UseTomlInstead
    implementation(platform("com.google.firebase:firebase-bom:33.1.2"))
    //noinspection UseTomlInstead
    implementation("com.google.firebase:firebase-analytics")

    // Add the dependency for the Realtime Database library
    // When using the BoM, you don't specify versions in Firebase library dependencies
    //noinspection UseTomlInstead
    implementation("com.google.firebase:firebase-database")

    // Firestore
    // When using the BoM, you don't specify versions in Firebase library dependencies
    //noinspection UseTomlInstead
    implementation("com.google.firebase:firebase-firestore")

    // Add the dependency for the Firebase Authentication library
    // When using the BoM, you don't specify versions in Firebase library dependencies
    //noinspection UseTomlInstead
    implementation("com.google.firebase:firebase-auth")

    // Add the dependency for the Firebase Storage library
    // When using the BoM, you don't specify versions in Firebase library dependencies
    //noinspection UseTomlInstead
    implementation("com.google.firebase:firebase-storage")

}