package br.com.eduardoamaral.desafiointelbras.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.Res
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.device_kind_alarm
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.device_kind_camera
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.device_type_alarm
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.device_type_video
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.form_type_alarm
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.form_type_video
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.ic_device_alarm
import br.com.eduardoamaral.desafiointelbras.core.ui.resources.ic_device_camera
import br.com.eduardoamaral.desafiointelbras.domain.model.DeviceType
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

/**
 * Ícone do tipo dentro de uma caixa só com borda, como no wireframe (lista e informações).
 * Sem fundo próprio: a caixa fica com a mesma cor da célula onde está.
 */
@Composable
fun DeviceTypeIcon(type: DeviceType, modifier: Modifier = Modifier) {
    // Ícones exportados do Style Guide do Figma (composeResources/drawable). O tint segue o tema.
    val icon = when (type) {
        DeviceType.VIDEO -> Res.drawable.ic_device_camera
        DeviceType.ALARM -> Res.drawable.ic_device_alarm
    }
    Box(
        modifier = modifier
            .size(40.dp)
            .border(1.dp, MaterialTheme.colorScheme.surfaceContainerHigh, MaterialTheme.shapes.small), // #F1F1F1
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = stringResource(type.descriptionRes()),
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(20.dp),
        )
    }
}

/** Descrição longa, para leitores de tela. */
private fun DeviceType.descriptionRes(): StringResource = when (this) {
    DeviceType.VIDEO -> Res.string.device_type_video
    DeviceType.ALARM -> Res.string.device_type_alarm
}

/** "Câmera" / "Alarme": título do menu de ações. */
@Composable
fun DeviceType.kindText(): String = stringResource(
    when (this) {
        DeviceType.VIDEO -> Res.string.device_kind_camera
        DeviceType.ALARM -> Res.string.device_kind_alarm
    },
)

/** "Vídeo" / "Alarme": seletor do formulário e linha "Tipo" das informações. */
@Composable
fun DeviceType.labelText(): String = stringResource(
    when (this) {
        DeviceType.VIDEO -> Res.string.form_type_video
        DeviceType.ALARM -> Res.string.form_type_alarm
    },
)

/** "1A2B3C4D5E6F" -> "1A:2B:3C:4D:5E:6F". A API guarda sem separador; exibimos como no wireframe. */
fun String.formatMac(): String = chunked(2).joinToString(":")
