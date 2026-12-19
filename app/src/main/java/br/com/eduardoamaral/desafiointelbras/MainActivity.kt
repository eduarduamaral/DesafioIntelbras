package br.com.eduardoamaral.desafiointelbras

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import br.com.eduardoamaral.desafiointelbras.ui.common.UserMessageBus
import br.com.eduardoamaral.desafiointelbras.ui.navigation.AppNavHost
import br.com.eduardoamaral.desafiointelbras.ui.theme.DesafioIntelbrasTheme
import org.koin.android.ext.android.inject

class MainActivity : ComponentActivity() {

    private val messageBus: UserMessageBus by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DesafioIntelbrasTheme {
                AppNavHost(messageBus = messageBus)
            }
        }
    }
}
