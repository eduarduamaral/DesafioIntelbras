// Base visual compartilhada pelas features: tema, componentes, mensagens de erro e o
// barramento de Snackbars. Conhece o domínio (para traduzir erros), nunca os dados.
// Kotlin Multiplatform com alvo Android; por ora o código e os recursos ficam em src/androidMain,
// e a ida para o commonMain (Compose Multiplatform) vem nas próximas etapas.
plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
    alias(libs.plugins.kotlin.compose)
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
        // Desligado por padrão num módulo KMP; sem ele os textos, a fonte e os ícones
        // (src/androidMain/res) não entram no módulo e o R não é gerado.
        androidResources {
            enable = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            api(project(":core:domain"))
            implementation(libs.koin.core)
        }
        androidMain.dependencies {
            // api: os componentes expõem tipos do Compose (Modifier, ImageVector...) para as features.
            api(project.dependencies.platform(libs.androidx.compose.bom))
            api(libs.androidx.compose.material3)
            api(libs.androidx.compose.material.icons.extended)
            api(libs.androidx.compose.ui)
            api(libs.androidx.compose.ui.graphics)
        }
        getByName("androidHostTest").dependencies {
            implementation(libs.junit)
        }
    }
}

detekt {
    // O padrão do detekt é src/main e src/test; num módulo KMP o código fica em src/<sourceSet>.
    source.setFrom(fileTree("src") { include("**/*.kt") })
}
