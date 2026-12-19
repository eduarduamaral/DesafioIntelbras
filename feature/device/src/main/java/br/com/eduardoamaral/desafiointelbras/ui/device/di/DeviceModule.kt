package br.com.eduardoamaral.desafiointelbras.ui.device.di

import br.com.eduardoamaral.desafiointelbras.ui.device.details.DeviceDetailsViewModel
import br.com.eduardoamaral.desafiointelbras.ui.device.form.DeviceFormViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/**
 * O que esta feature oferece ao Koin. O SavedStateHandle dos ViewModels (com o deviceId da
 * rota) é entregue pelo próprio Koin, a partir da entrada da navegação.
 */
val deviceModule = module {
    viewModelOf(::DeviceFormViewModel)
    viewModelOf(::DeviceDetailsViewModel)
}
