package br.com.eduardoamaral.desafiointelbras.di

import android.content.Context
import androidx.lifecycle.SavedStateHandle
import androidx.work.WorkerParameters
import org.junit.Test
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.dsl.module
import org.koin.test.verify.verify

/**
 * O Hilt conferia o grafo na compilação; o Koin só descobre uma dependência faltando quando
 * o app tenta criá-la. Este teste devolve essa garantia: para cada ViewModel e worker
 * declarado com construtor (viewModelOf, workerOf), confere que tudo o que ele pede está
 * registrado. Context, WorkerParameters e SavedStateHandle vêm do Android em tempo de execução.
 */
@OptIn(KoinExperimentalAPI::class)
class AppModulesTest {

    @Test
    fun `todas as dependencias das telas e do worker estao registradas`() {
        module { includes(appModules) }.verify(
            extraTypes = listOf(Context::class, WorkerParameters::class, SavedStateHandle::class),
        )
    }
}
