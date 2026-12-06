import java.util.Properties

plugins { id("com.android.application") }

android {
    namespace = "dev.tml.renderer.angle"
    compileSdk = 37
    defaultConfig {
        applicationId = "dev.tml.renderer.angle"
        minSdk = 35
        targetSdk = 37
        versionCode = 2
        versionName = "2.1.1-63ca6dbc"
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
