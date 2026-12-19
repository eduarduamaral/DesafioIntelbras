package br.com.eduardoamaral.desafiointelbras.ui.di

import br.com.eduardoamaral.desafiointelbras.ui.common.UserMessageBus
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

/** Um único barramento de Snackbars: quem publica (ViewModels) e quem exibe (raiz da UI). */
val coreUiModule = module {
    singleOf(::UserMessageBus)
}
