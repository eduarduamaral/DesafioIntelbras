package br.com.eduardoamaral.desafiointelbras.ui.dashboard.di

import br.com.eduardoamaral.desafiointelbras.ui.dashboard.DashboardViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/** O que esta feature oferece ao Koin. Repositório e rede vêm de quem monta o app. */
val dashboardModule = module {
    viewModelOf(::DashboardViewModel)
}
