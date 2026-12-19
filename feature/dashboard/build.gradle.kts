// Lista de dispositivos: busca, filtros, favoritos, remoção e o aviso de sincronização.
plugins {
    alias(libs.plugins.desafio.kmp.feature)
}

kotlin {
    android {
        namespace = "br.com.eduardoamaral.desafiointelbras.feature.dashboard"
        // Os mesmos valores dos outros módulos (build-logic, objeto Sdk).
        compileSdk = 36
        minSdk = 29

        // Testes dos ViewModels na JVM (testAndroidHostTest).
        withHostTest {
            isIncludeAndroidResources = true
        }
        // Testes de tela com Compose UI Test, no aparelho: src/androidDeviceTest.
        withDeviceTest {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
        // Desligado por padrão num módulo KMP; sem ele os recursos do Compose Resources (textos
        // em composeResources) não entram no APK.
        androidResources {
            enable = true
        }
    }

    sourceSets {
        androidMain.dependencies {
            // @Preview das telas (o Android Studio mostra os previews). Sem versão: vem do BOM.
            implementation(project.dependencies.platform(libs.androidx.compose.bom))
            implementation(libs.androidx.compose.ui.tooling.preview)
        }
        getByName("androidHostTest").dependencies {
            implementation(project(":core:testing"))
            implementation(libs.junit)
            implementation(libs.kotlinx.coroutines.test)
        }
        getByName("androidDeviceTest").dependencies {
            implementation(project.dependencies.platform(libs.androidx.compose.bom))
            implementation(libs.androidx.compose.ui.test.junit4)
            // Declara a Activity que o createComposeRule abre.
            implementation(libs.androidx.compose.ui.test.manifest)
            implementation(libs.kotlinx.coroutines.test)
            implementation(libs.androidx.junit)
            implementation(libs.androidx.espresso.core)
        }
    }
}

compose.resources {
    // Público para os testes do módulo (androidHostTest e androidDeviceTest) usarem o Res sem
    // depender da visibilidade internal entre compilações.
    publicResClass = true
    // Cada módulo gera o seu próprio Res; o do :core:ui fica em outro pacote (import "as CoreRes").
    packageOfResClass = "br.com.eduardoamaral.desafiointelbras.feature.dashboard.resources"
    // "auto" só gera o Res se o módulo declarar a biblioteca de recursos; aqui ela vem do :core:ui.
    generateResClass = always
}
