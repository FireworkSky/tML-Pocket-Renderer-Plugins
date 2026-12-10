import java.util.Properties

plugins { id("com.android.application") }

android {
    namespace = "dev.tml.renderer.gl4es"
    compileSdk = 37
    defaultConfig {
        applicationId = "dev.tml.renderer.gl4es"
        minSdk = 28
        targetSdk = 37
        versionCode = 4
        versionName = "1.1.7-8197992.2"
    }
    val keyDir = File(System.getProperty("user.home"), ".android/tml-pocket-release")
    val credentials = keyDir.resolve("signing.properties")
    if (credentials.isFile) {
        val props = Properties().apply { credentials.inputStream().use { load(it) } }
        buildTypes.getByName("release").signingConfig = signingConfigs.create("localRelease") {
            storeFile = keyDir.resolve("release.p12")
            storeType = "PKCS12"
            storePassword = props.getProperty("storePassword")
            keyAlias = "tml-pocket"
            keyPassword = storePassword
        }
    }
}
