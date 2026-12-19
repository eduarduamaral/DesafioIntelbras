package br.com.eduardoamaral.desafiointelbras

import android.app.Application
import br.com.eduardoamaral.desafiointelbras.data.sync.SyncScheduler
import br.com.eduardoamaral.desafiointelbras.di.appModules
import org.koin.android.ext.android.get
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.workmanager.koin.workManagerFactory
import org.koin.core.context.startKoin

/**
 * Inicia o Koin e, com ele, o WorkManager: workManagerFactory() faz os workers serem criados
 * pelo Koin, para o SyncPendingOperationsWorker receber o repositório. Por isso a
 * inicialização automática do WorkManager é desligada no AndroidManifest.
 */
class DesafioApp : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@DesafioApp)
            workManagerFactory()
            modules(appModules)
        }
        // Envia o que ficou pendente de uma sessão anterior (ex.: app fechado offline).
        // Com a fila vazia, o worker termina na hora.
        get<SyncScheduler>().schedule()
    }
}
