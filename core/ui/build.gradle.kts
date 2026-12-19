// Base visual compartilhada pelas features: tema, componentes, mensagens de erro e o
// barramento de Snackbars. Conhece o domínio (para traduzir erros), nunca os dados.
// Kotlin Multiplatform com Compose Multiplatform. Em src/commonMain: tema, componentes e os
// recursos visuais (textos, fonte e ícones em composeResources), que funcionam no Android e no iOS.
// Em src/androidMain: o que ainda depende do Android (UserMessage com @StringRes, erros em
// res/values), até as features migrarem também.
plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.desafio.detekt)
}

kotlin {
    android {
        namespace = "br.com.eduardoamaral.desafiointelbras.core.ui"
        // Os mesmos valores dos outros módulos (build-logic, objeto Sdk).
        compileSdk = 36
        minSdk = 29

        // Testes na JVM, sem aparelho (testAndroidHostTest). Com os recursos incluídos, o R
        // (textos da UserMessage) fica no classpath do teste.
        withHostTest {
            isIncludeAndroidResources = true
        }
        // Desligado por padrão num módulo KMP. Sem ele o APK não recebe os recursos do Compose
        // Resources (o app quebra ao abrir com MissingResourceException) nem o R dos erros.
        androidResources {
            enable = true
        }
    }

    // Aparelho e simulador em Mac Apple Silicon. Os alvos iOS só compilam no Mac.
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonMain.dependencies {
            api(project(":core:domain"))
            implementation(libs.koin.core)

            // api: os componentes expõem tipos do Compose (Modifier, Painter...) e o Res para as features.
            api(compose.runtime)
            api(compose.foundation)
            api(compose.material3)
            api(compose.ui)
            api(compose.components.resources)
        }
        androidMain.dependencies {
            // No Android o BOM manda nas versões do Jetpack Compose. Os ícones "extended" ainda são
            // usados pelas features (Android); no iOS eles não existem, então só entram aqui.
            api(project.dependencies.platform(libs.androidx.compose.bom))
            api(libs.androidx.compose.material.icons.extended)
        }
        getByName("androidHostTest").dependencies {
            implementation(libs.junit)
        }
    }
}

compose.resources {
    // As features (módulos Android) usam o Res deste módulo.
    publicResClass = true
    packageOfResClass = "br.com.eduardoamaral.desafiointelbras.core.ui.resources"
}

detekt {
    // O padrão do detekt é src/main e src/test; num módulo KMP o código fica em src/<sourceSet>.
    source.setFrom(fileTree("src") { include("**/*.kt") })
}
