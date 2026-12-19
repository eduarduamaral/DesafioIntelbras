import dev.detekt.gradle.extensions.DetektExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * Módulo de feature em Kotlin Multiplatform: alvo Android (declarado no build.gradle.kts de cada
 * feature, com o namespace e os testes) e alvos iOS, mais o que toda tela usa: Compose
 * Multiplatform, ViewModel com Koin, Navigation type-safe e os módulos core. Uma feature nunca
 * depende de :core:data nem de outra feature; quem liga as features é o :app.
 */
class KmpFeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply(libs.pluginId("kotlin-multiplatform"))
        pluginManager.apply(libs.pluginId("android-kotlin-multiplatform-library"))
        pluginManager.apply(libs.pluginId("kotlin-compose"))
        pluginManager.apply(libs.pluginId("compose-multiplatform"))
        // Rotas @Serializable do Navigation.
        pluginManager.apply(libs.pluginId("kotlin-serialization"))
        pluginManager.apply("desafio.detekt")
        extensions.configure<KotlinMultiplatformExtension> {
            // Aparelho e simulador em Mac Apple Silicon. Os alvos iOS só compilam no Mac.
            iosArm64()
            iosSimulatorArm64()

            sourceSets.getByName("commonMain").dependencies {
                // Compose, Material 3 e o Res vêm do :core:ui (api).
                implementation(project(":core:ui"))
                implementation(project(":core:domain"))

                implementation(libs.library("jetbrains-lifecycle-runtime-compose"))
                implementation(libs.library("jetbrains-lifecycle-viewmodel-compose"))
                implementation(libs.library("jetbrains-navigation-compose"))
                // koinViewModel() nas telas e viewModelOf() no módulo Koin de cada feature.
                implementation(libs.library("koin-compose-viewmodel"))
                implementation(libs.library("kotlinx-serialization-json"))
            }
        }
        // O padrão do detekt é src/main e src/test; num módulo KMP o código fica em src/<sourceSet>.
        extensions.configure<DetektExtension> {
            source.setFrom(fileTree("src") { include("**/*.kt") })
        }
    }
}
