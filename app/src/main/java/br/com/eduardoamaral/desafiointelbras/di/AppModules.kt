package br.com.eduardoamaral.desafiointelbras.di

import android.util.Log
import br.com.eduardoamaral.desafiointelbras.BuildConfig
import br.com.eduardoamaral.desafiointelbras.data.DataContainer
import br.com.eduardoamaral.desafiointelbras.data.createAndroidDataContainer
import br.com.eduardoamaral.desafiointelbras.data.remote.ApiConfig
import br.com.eduardoamaral.desafiointelbras.data.sync.SyncScheduler
import br.com.eduardoamaral.desafiointelbras.domain.network.NetworkMonitor
import br.com.eduardoamaral.desafiointelbras.domain.repository.DeviceRepository
import br.com.eduardoamaral.desafiointelbras.sync.SyncPendingOperationsWorker
import br.com.eduardoamaral.desafiointelbras.sync.WorkManagerSyncScheduler
import br.com.eduardoamaral.desafiointelbras.ui.dashboard.di.dashboardModule
import br.com.eduardoamaral.desafiointelbras.ui.device.di.deviceModule
import br.com.eduardoamaral.desafiointelbras.ui.di.coreUiModule
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.workmanager.dsl.workerOf
import org.koin.dsl.module

// Tag fixa para filtrar no Logcat: tag:DesafioHttp
private const val HTTP_LOG_TAG = "DesafioHttp"

/**
 * Liga a camada de dados ao Koin. O :core:data não conhece o Koin: ele entrega um
 * [DataContainer] pronto, e aqui só expomos o que as telas e o worker pedem.
 */
val dataModule = module {
    single<SyncScheduler> { WorkManagerSyncScheduler(androidContext()) }
    single {
        createAndroidDataContainer(
            context = androidContext(),
            // O token vem do local.properties (ou da variável API_TOKEN), nunca do repositório.
            apiConfig = ApiConfig(baseUrl = BuildConfig.API_BASE_URL, token = BuildConfig.API_TOKEN),
            syncScheduler = get(),
            httpLog = if (BuildConfig.DEBUG) { message -> Log.d(HTTP_LOG_TAG, message) } else null,
        )
    }
    single<DeviceRepository> { get<DataContainer>().repository }
    single<NetworkMonitor> { get<DataContainer>().networkMonitor }
    workerOf(::SyncPendingOperationsWorker)
}

/** Tudo o que o app registra no Koin: dados, base de UI e as duas features. */
val appModules = listOf(dataModule, coreUiModule, dashboardModule, deviceModule)
