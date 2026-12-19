package br.com.eduardoamaral.desafiointelbras.ui.common

import br.com.eduardoamaral.desafiointelbras.core.ui.resources.Res
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.error_conflict
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.error_invalid_data
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.error_invalid_data_detail
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.error_network
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.error_not_found
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.error_server
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.error_timeout
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.error_unauthorized
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.error_unknown
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.form_error_already_exists
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.form_error_invalid_alarm_password
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.form_error_invalid_mac
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.form_error_required
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.form_error_too_long
import br.com.eduardoamaral.desafiointelbras.domain.model.AppError
import br.com.eduardoamaral.desafiointelbras.domain.model.ValidationError
import org.jetbrains.compose.resources.StringResource

fun AppError.messageRes(): StringResource = when (this) {
    AppError.Network -> Res.string.error_network
    AppError.Timeout -> Res.string.error_timeout
    AppError.Unauthorized -> Res.string.error_unauthorized
    AppError.NotFound -> Res.string.error_not_found
    AppError.Conflict -> Res.string.error_conflict
    is AppError.InvalidData -> Res.string.error_invalid_data
    is AppError.Server -> Res.string.error_server
    AppError.Unknown -> Res.string.error_unknown
}

/** Mensagem de Snackbar para um erro. Se o servidor explicou o motivo, ele aparece para o usuário. */
fun AppError.toUserMessage(): UserMessage {
    val serverMessage = (this as? AppError.InvalidData)?.serverMessage
    return if (serverMessage != null) {
        UserMessage(Res.string.error_invalid_data_detail, isError = true, formatArgs = listOf(serverMessage))
    } else {
        UserMessage(messageRes(), isError = true)
    }
}

fun ValidationError.messageRes(): StringResource = when (this) {
    ValidationError.REQUIRED -> Res.string.form_error_required
    ValidationError.TOO_LONG -> Res.string.form_error_too_long
    ValidationError.INVALID_MAC -> Res.string.form_error_invalid_mac
    ValidationError.INVALID_ALARM_PASSWORD -> Res.string.form_error_invalid_alarm_password
    ValidationError.ALREADY_EXISTS -> Res.string.form_error_already_exists
}
