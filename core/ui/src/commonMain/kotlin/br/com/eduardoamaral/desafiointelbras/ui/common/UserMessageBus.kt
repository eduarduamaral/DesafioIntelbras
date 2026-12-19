package br.com.eduardoamaral.desafiointelbras.ui.common

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import org.jetbrains.compose.resources.StringResource

data class UserMessage(
    val text: StringResource,
    val isError: Boolean = false,
    /** Valores para os %1$s da string (Compose Resources só aceita %<n>$s e %<n>$d). */
    val formatArgs: List<Any> = emptyList(),
)

/**
 * Canal único de Snackbars do app. Os ViewModels publicam e a raiz da UI exibe.
 * Uma instância só, registrada no Koin (coreUiModule).
 * Resolve o caso "salvei no formulário e voltei pro dashboard": a mensagem sobrevive à navegação.
 * Channel (e não SharedFlow) porque cada mensagem deve ser consumida exatamente uma vez.
 */
class UserMessageBus {
    private val channel = Channel<UserMessage>(Channel.BUFFERED)
    val messages: Flow<UserMessage> = channel.receiveAsFlow()

    fun send(message: UserMessage) {
        channel.trySend(message)
    }
}
