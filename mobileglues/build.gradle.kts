import java.util.Properties

plugins { id("com.android.application") }

android {
    namespace = "dev.tml.renderer.mobileglues"
    compileSdk = 37
    defaultConfig {
        applicationId = "dev.tml.renderer.mobileglues"
        minSdk = 28
        targetSdk = 37
        versionCode = 1
        versionName = "2.0.1.1"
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
