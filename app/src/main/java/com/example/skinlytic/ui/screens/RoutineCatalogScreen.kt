package com.example.skinlytic.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.skinlytic.R
import com.example.skinlytic.ui.components.CosmeticCard
import com.example.skinlytic.ui.components.ExpirationFilterToggle
import com.example.skinlytic.ui.viewmodel.CosmeticViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoutineCatalogScreen(
    viewModel: CosmeticViewModel,
    onCosmeticClick: (Int) -> Unit,
    isDaytime: Boolean,
    onSwitchRoutine: () -> Unit,
    onGoHome: () -> Unit,
    onAddCosmetic: () -> Unit
) {
    val coroutineScope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    val cosmetics by
    if (isDaytime) { viewModel.CosmeticsDayList.collectAsStateWithLifecycle() // Rutina Diurna
    } else { viewModel.CosmeticsNightList.collectAsStateWithLifecycle() } // Rutina Nocturna

    var showExpired by remember { mutableStateOf(false) }

    val (expiredList, activeList) = remember(cosmetics) {
        cosmetics.partition { cosmetic ->
            viewModel.getExpirationInfo(cosmetic.openingDate, cosmetic.paoMonths).second
        }
    }

    // Cosméticos mostrados (Vigentes o Caducados)
    val displayedCosmetics = if (showExpired) expiredList else activeList

    val headerBgRes = if (isDaytime) { R.drawable.routinetop_day
    } else { R.drawable.routinetop_night }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier.width(250.dp) // Reducir ancho del menú
            ) {
                // Cabecera del Menú Lateral
                Box(modifier = Modifier.fillMaxWidth().padding(24.dp)) {
                    Text(
                        text = "Skinlytic", // Título de la aplicación
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                HorizontalDivider()
                Spacer(modifier = Modifier.height(12.dp))

                NavigationDrawerItem( // Añadir cosmético
                    icon = { Icon(Icons.Default.Add, contentDescription = null) },
                    label = { Text(text = stringResource(id = R.string.add_cosmetic)) },
                    selected = false,
                    onClick = {
                        coroutineScope.launch { drawerState.close() }
                        onAddCosmetic()
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )

                NavigationDrawerItem( // Ir al otro catálogo (diurna <-> nocturna)
                    icon = { Icon(Icons.Default.Sync, contentDescription = null) },
                    label = { Text(text = stringResource(id =
                        if (isDaytime) R.string.go_night_routine else R.string.go_day_routine)) },
                    selected = false,
                    onClick = {
                        coroutineScope.launch { drawerState.close() }
                        onSwitchRoutine()
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )

                NavigationDrawerItem( // Volver al inicio
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text(text = stringResource(id = R.string.go_home)) },
                    selected = false,
                    onClick = {
                        coroutineScope.launch { drawerState.close() }
                        onGoHome()
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                ) {
                    Image(
                        painter = painterResource(id = headerBgRes),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.matchParentSize()
                    )
                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Spacer(modifier = Modifier.height(15.dp))
                        TopAppBar(
                            title = {
                                Column {
                                    Text(
                                        text = stringResource(
                                            id =
                                                if (isDaytime) R.string.day_routine else R.string.night_routine
                                        ),
                                        color = Color.White,
                                        fontSize = 32.sp
                                    )
                                    Text(
                                        text = stringResource(
                                            id =
                                                if (isDaytime) R.string.txt_day_routine else R.string.txt_night_routine
                                        ),
                                        color = Color.White,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            },
                            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        ExpirationFilterToggle( // Filtro estilo cápsula
                            showExpired = showExpired,
                            onFilterChange = { showExpired = it },
                            activeCount = activeList.size,
                            expiredCount = expiredList.size,
                            modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 14.dp)
                        )
                    }
                }
            },
            // Botón de hamburguesa para abrir el Drawer
            floatingActionButton = {
                FilledTonalIconButton(
                    onClick = { coroutineScope.launch { drawerState.open() } },
                    modifier = Modifier
                        .padding(start = 10.dp)
                        .size(56.dp)
                ) {
                    Icon(
                        Icons.Default.Menu,
                        contentDescription = stringResource(id = R.string.btn_menu)
                    )
                }
            },
            // Posición del botón del Drawer (abajo a la derecha)
            floatingActionButtonPosition = FabPosition.End
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier.padding(innerPadding),
                contentPadding = PaddingValues(19.dp),
                verticalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                items(items = displayedCosmetics, key = { p -> p.id }) { cosmetic ->
                    // Obtención de valores por medio del cálculo del ViewModel
                    val (formattedDate, isExpired) = viewModel.getExpirationInfo(
                        openingDate = cosmetic.openingDate,
                        paoMonths = cosmetic.paoMonths
                    )

                    CosmeticCard(
                        cosmetic = cosmetic,
                        formattedDate = formattedDate,
                        isExpired = isExpired,
                        onCosmeticClick = { onCosmeticClick(cosmetic.id) }
                    )
                }
            }
        }
    }
}
