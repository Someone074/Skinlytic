package com.example.skinlytic.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.skinlytic.R
import com.example.skinlytic.data.local.CosmeticEntity
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow

@Composable
fun CosmeticCard(
    cosmetic: CosmeticEntity,
    formattedDate: String,
    isExpired: Boolean,
    onCosmeticClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val expirationText = stringResource(
        id = if (isExpired) R.string.expired_on else R.string.expires_on,
        formattedDate
    )

    val statusColor = if (isExpired) { MaterialTheme.colorScheme.error
    } else { MaterialTheme.colorScheme.onSurfaceVariant }

    Card(
        shape = RoundedCornerShape(18.dp), // Bordes redondeados suaves
        modifier = modifier
            .fillMaxWidth()
            .clickable { onCosmeticClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Miniatura cuadrada compacta
            Image(
                painter = painterResource(id = R.drawable.default_image),
                contentDescription = stringResource(R.string.default_desc),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(14.dp))
            )

            Spacer(modifier = Modifier.width(14.dp))

            // Bloque de textos
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Paso y categoría
                Text(
                    text = stringResource(
                        id = R.string.step_details,
                        cosmetic.step,
                        cosmetic.stepName
                    ),
                    style = MaterialTheme.typography.labelMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // Nombre del producto
                Text(
                    text = cosmetic.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // Fecha de caducidad con icono
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (isExpired) { Icons.Outlined.ErrorOutline
                        } else { Icons.Default.DateRange },
                        contentDescription = stringResource(id = R.string.expiration_desc),
                        modifier = Modifier.size(15.dp),
                        tint = statusColor
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = expirationText,
                        style = MaterialTheme.typography.bodySmall,
                        color = statusColor,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Flecha a la derecha
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = stringResource(id = R.string.access_cosmetic),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
