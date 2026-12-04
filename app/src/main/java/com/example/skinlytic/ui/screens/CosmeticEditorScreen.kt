package com.example.skinlytic.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.skinlytic.R
import com.example.skinlytic.ui.components.InputField
import com.example.skinlytic.ui.components.formatDateDotMonthYear
import com.example.skinlytic.ui.components.parseDateDotMonthYearToMillis
import com.example.skinlytic.ui.viewmodel.CosmeticViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CosmeticEditorScreen(
    cosmeticId: Int,
    isDaytime: Boolean,
    viewModel: CosmeticViewModel,
    onComeback: () -> Unit, // Volver
    onSavedCosmetic: (Boolean) -> Unit // Cambiar de rutina
) {
    val scrollState = rememberScrollState()

    var name by remember { mutableStateOf("") }
    var stepName by remember { mutableStateOf("") }
    var step by remember { mutableStateOf("") }
    var openingDate by remember { mutableStateOf("") }
    var paoMonths by remember { mutableStateOf("") }
    var composition by remember { mutableStateOf("") }

    // Checkbox invertido respecto a isDaytime inicial: marcado si es para uso nocturno
    var isNightUsage by remember(isDaytime) { mutableStateOf(!isDaytime) }

    var openingDateMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var openingDateText by remember { mutableStateOf(formatDateDotMonthYear(openingDateMillis)) }

    LaunchedEffect(cosmeticId) {
        if (cosmeticId > 0) {
            viewModel.getCosmeticById(cosmeticId)?.let { cosmetic ->
                name = cosmetic.name
                stepName = cosmetic.stepName
                step = cosmetic.step.toString()
                openingDateMillis = cosmetic.openingDate
                openingDate = formatDateDotMonthYear(cosmetic.openingDate)
                paoMonths = cosmetic.paoMonths.toString()
                composition = cosmetic.composition
                isNightUsage = !cosmetic.isDaytime
            }
        } else {
            openingDate = formatDateDotMonthYear(openingDateMillis)
        }
    }

    val headerContentColor = if (!isNightUsage) { MaterialTheme.colorScheme.onPrimaryContainer
    } else { MaterialTheme.colorScheme.onSecondaryContainer }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column(
                        modifier = Modifier.padding(start = 12.dp), // Espacio entre botón y texto
                        verticalArrangement = Arrangement.spacedBy(2.dp) // Espacio entre título y subtítulo
                    ) {
                        Text(
                            text = stringResource(
                                id = if (cosmeticId > 0) R.string.edit_cosmetic else R.string.add_cosmetic
                            ),
                            color = headerContentColor,
                            style = MaterialTheme.typography.titleLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = stringResource(
                                id = if (!isNightUsage) R.string.day_routine else R.string.night_routine
                            ),
                            color = headerContentColor.copy(alpha = 0.85f),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                },
                navigationIcon = {
                    FilledTonalIconButton(
                        onClick = onComeback,
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .size(44.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = stringResource(id = R.string.btn_back)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.default_image),
                contentDescription = stringResource(id = R.string.default_desc),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(115.dp)
                    .clip(RoundedCornerShape(16.dp)) // Cuadrado redondeado
                    .border(
                        width = 3.dp,
                        color = Color.White,
                        shape = RoundedCornerShape(16.dp)
                    )
            )

            Spacer(modifier = Modifier.height(12.dp))

            InputField(valor = name, onChange = { name = it }, etiqueta = R.string.field_name, keyboardType = KeyboardType.Text)
            InputField(valor = stepName, onChange = { stepName = it }, etiqueta = R.string.field_stepname, keyboardType = KeyboardType.Text)

            InputField(valor = step,
                onChange = { newValue ->
                    if (newValue.all { it.isDigit() }) step = newValue
                },
                etiqueta = R.string.field_step, keyboardType = KeyboardType.Number)

            InputField(
                valor = openingDate,
                onChange = { nuevoTexto ->
                    openingDate = nuevoTexto
                    parseDateDotMonthYearToMillis(nuevoTexto)?.let { parsedMillis ->
                        openingDateMillis = parsedMillis
                    }
                },
                etiqueta = R.string.field_openingDate,
                keyboardType = KeyboardType.Text
            )

            InputField(
                valor = paoMonths,
                onChange = { newValue ->
                    if (newValue.all { it.isDigit() }) paoMonths = newValue
                },
                etiqueta = R.string.field_pao, keyboardType = KeyboardType.Number)

            InputField(valor = composition, onChange = { composition = it }, etiqueta = R.string.field_composition, keyboardType = KeyboardType.Text)

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 19.dp, vertical = 6.dp)
            ) {
                Checkbox(
                    checked = isNightUsage,
                    onCheckedChange = { isNightUsage = it } // Oportunidad de cambiar de rutina
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(id = R.string.use_at_night),
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            val parsedStep = step.toIntOrNull()
            val parsedOpeningDateMillis = parseDateDotMonthYearToMillis(openingDate)
            val parsedPaoMonths = paoMonths.toIntOrNull()
            val isFormValid = name.isNotBlank() &&
                    stepName.isNotBlank() &&
                    parsedStep != null && parsedStep > 0 &&
                    parsedOpeningDateMillis != null &&
                    parsedPaoMonths != null && parsedPaoMonths > 0

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 19.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {
                        if (!isFormValid) return@Button

                        val finalOpeningDate = parsedOpeningDateMillis ?: openingDateMillis
                        val parsedPao = paoMonths.toIntOrNull() ?: 6
                        val parsedStep = step.toIntOrNull() ?: 1
                        val finalIsDaytime = !isNightUsage

                        if (cosmeticId > 0) {
                            viewModel.updateCosmetic(
                                id = cosmeticId,
                                name = name,
                                stepName = stepName,
                                openingDate = finalOpeningDate,
                                paoMonths = parsedPao,
                                step = parsedStep,
                                composition = composition,
                                isDaytime = finalIsDaytime
                            )
                        } else {
                            viewModel.addCosmetic(
                                name = name,
                                stepName = stepName,
                                openingDate = finalOpeningDate,
                                paoMonths = parsedPao,
                                step = parsedStep,
                                composition = composition,
                                isDaytime = finalIsDaytime
                            )
                        }
                        onSavedCosmetic(finalIsDaytime)
                    },
                    enabled = isFormValid,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Text(
                        text = stringResource(id = R.string.save_changes),
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                // Botón de eliminar (solo visible al editar un cosmético existente)
                if (cosmeticId > 0) {
                    FilledIconButton(
                        onClick = {
                            viewModel.deleteCosmetic(cosmeticId)
                            onComeback()
                        },
                        shape = CircleShape,
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = MaterialTheme.colorScheme.error,
                            contentColor = MaterialTheme.colorScheme.onError
                        ),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Eliminar cosmético"
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}