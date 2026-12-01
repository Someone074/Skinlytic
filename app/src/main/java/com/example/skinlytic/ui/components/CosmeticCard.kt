package com.example.skinlytic.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.skinlytic.R
import com.example.skinlytic.data.local.CosmeticEntity

@Composable
fun CosmeticCard(
    cosmetic: CosmeticEntity,
    formattedDate: String,
    isExpired: Boolean,
    onCosmeticClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Cambio de texto por caducidad
    val expirationText = stringResource(
        id = if (isExpired) R.string.expired_on else R.string.expires_on,
        formattedDate
    )

    // Cambio de color por caducidad
    val statusColor = if (isExpired) { MaterialTheme.colorScheme.error
    } else { MaterialTheme.colorScheme.onSurfaceVariant }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onCosmeticClick() }
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.default_image),
                contentDescription = stringResource(R.string.default_desc),
                modifier = Modifier.clip(RoundedCornerShape(10.dp))
            )
            Column (modifier = Modifier.weight(1f)) {
                Text(text = stringResource(id =
                    R.string.step_details, cosmetic.step, cosmetic.stepName),
                    style = MaterialTheme.typography.titleMedium) // Revisar: Añadir color
                Text(text = cosmetic.name, style = MaterialTheme.typography.titleMedium)

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (isExpired) Icons.Outlined.ErrorOutline // Icono dinámico por caducidad
                        else Icons.Default.DateRange,
                        contentDescription = stringResource(id = R.string.expiration_desc),
                        modifier = Modifier.size(16.dp),
                        tint = statusColor // Color dinámico por caducidad
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = expirationText,
                        style = MaterialTheme.typography.bodySmall,
                        color = statusColor
                    )
                }
            }
            Modifier.weight(1f)
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = stringResource(id = R.string.access_cosmetic)
            )
        }
    }
}
