package com.example.skinlytic.ui.screens

import androidx.compose.foundation.Image
import com.example.skinlytic.ui.components.RoutineImageCard
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.skinlytic.R
import com.example.skinlytic.ui.components.WeatherTipCard

@Composable
fun HomeScreen(
    onOpenDayRoutine: () -> Unit,
    onOpenNightRoutine: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Image(
        painter = painterResource(id = R.drawable.home_bg),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize()
    )

    Scaffold(
        containerColor = Color.Transparent,
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Fecha y saludo principal
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = stringResource(id = R.string.home_date),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White
                )
                Text(
                    text = stringResource(id = R.string.home_greeting),
                    style = MaterialTheme.typography.headlineLarge,
                    color = Color.White
                )
            }

            // Tarjeta informativa de clima / consejo del día
            WeatherTipCard()

            Spacer(modifier = Modifier.height(100.dp))

            // Cabecera de sección de rutinas
            Text(
                text = stringResource(id = R.string.home_routines_title),
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                modifier = Modifier.padding(top = 4.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Tarjeta Rutina diurna
                RoutineImageCard(
                    title = stringResource(id = R.string.day_routine),
                    backgroundRes = R.drawable.routineaccess_day,
                    icon = R.drawable.sun,
                    contentColor = Color(0xFF3E2D26),
                    onClick = onOpenDayRoutine,
                    modifier = Modifier.weight(1f)
                )

                // Tarjeta Rutina nocturna
                RoutineImageCard(
                    title = stringResource(id = R.string.night_routine),
                    backgroundRes = R.drawable.routineaccess_night,
                    icon = R.drawable.moon,
                    contentColor = Color.White,
                    onClick = onOpenNightRoutine,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(140.dp))

            // Frase para motivar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.leaf),
                    contentDescription = null,
                    tint = Color.Unspecified,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    text = stringResource(id = R.string.home_footer_quote),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White
                )
            }
        }
    }
}