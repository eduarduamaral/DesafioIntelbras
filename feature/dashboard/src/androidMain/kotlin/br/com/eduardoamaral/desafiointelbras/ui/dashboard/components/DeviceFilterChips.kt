package br.com.eduardoamaral.desafiointelbras.ui.dashboard.components

import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.eduardoamaral.desafiointelbras.domain.model.DeviceFilter
import br.com.eduardoamaral.desafiointelbras.feature.dashboard.resources.Res
import br.com.eduardoamaral.desafiointelbras.feature.dashboard.resources.filter_alarms
import br.com.eduardoamaral.desafiointelbras.feature.dashboard.resources.filter_all
import br.com.eduardoamaral.desafiointelbras.feature.dashboard.resources.filter_cameras
import br.com.eduardoamaral.desafiointelbras.feature.dashboard.resources.filter_favorites
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun DeviceFilterChips(
    selected: DeviceFilter,
    onSelected: (DeviceFilter) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        DeviceFilter.entries.forEach { filter ->
            FilterChip(
                selected = filter == selected,
                onClick = { onSelected(filter) },
                label = { Text(stringResource(filter.labelRes()), style = MaterialTheme.typography.labelMedium) },
                shape = CircleShape,
                border = null,
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = colors.surfaceContainerHigh,
                    labelColor = colors.onSurface,
                    selectedContainerColor = colors.primaryContainer,
                    selectedLabelColor = colors.primary,
                ),
            )
        }
    }
}

private fun DeviceFilter.labelRes(): StringResource = when (this) {
    DeviceFilter.ALL -> Res.string.filter_all
    DeviceFilter.FAVORITES -> Res.string.filter_favorites
    DeviceFilter.VIDEO -> Res.string.filter_cameras
    DeviceFilter.ALARM -> Res.string.filter_alarms
}
