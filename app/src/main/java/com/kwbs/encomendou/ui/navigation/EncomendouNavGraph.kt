package com.kwbs.encomendou.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.kwbs.encomendou.data.repository.EncomendaRepository
import com.kwbs.encomendou.ui.screens.detalhes.DetalhesScreen
import com.kwbs.encomendou.ui.screens.detalhes.DetalhesViewModel
import com.kwbs.encomendou.ui.screens.formulario.FormularioScreen
import com.kwbs.encomendou.ui.screens.formulario.FormularioViewModel
import com.kwbs.encomendou.ui.screens.inicio.InicioScreen
import com.kwbs.encomendou.ui.screens.inicio.InicioViewModel
import com.kwbs.encomendou.ui.screens.listagem.ListagemScreen
import com.kwbs.encomendou.ui.screens.listagem.ListagemViewModel
import com.kwbs.encomendou.ui.util.AppViewModelFactory

@Composable
fun EncomendouAppScaffold(
    repository: EncomendaRepository,
    navController: NavHostController = rememberNavController()
) {
    val factory = AppViewModelFactory(repository)
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route

    val mostrarBottomBar = currentDestination == Screen.Inicio.route || currentDestination == Screen.Listagem.route

    Scaffold(
        bottomBar = {
            if (mostrarBottomBar) {
                NavigationBar {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Home, contentDescription = "Início") },
                        label = { Text("Início") },
                        selected = currentDestination == Screen.Inicio.route,
                        onClick = {
                            navController.navigate(Screen.Inicio.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Encomendas") },
                        label = { Text("Encomendas") },
                        selected = currentDestination == Screen.Listagem.route,
                        onClick = {
                            navController.navigate(Screen.Listagem.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Inicio.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Inicio.route) {
                val viewModel: InicioViewModel = viewModel(factory = factory)
                InicioScreen(
                    viewModel = viewModel,
                    onNavegarParaCriar = {
                        navController.navigate(Screen.Formulario.criarRota())
                    },
                    onNavegarParaListagem = {
                        navController.navigate(Screen.Listagem.route)
                    },
                    onNavegarParaDetalhes = { id ->
                        navController.navigate(Screen.Detalhes.criarRota(id))
                    }
                )
            }

            composable(Screen.Listagem.route) {
                val viewModel: ListagemViewModel = viewModel(factory = factory)
                ListagemScreen(
                    viewModel = viewModel,
                    onNavegarParaCriar = {
                        navController.navigate(Screen.Formulario.criarRota())
                    },
                    onNavegarParaDetalhes = { id ->
                        navController.navigate(Screen.Detalhes.criarRota(id))
                    }
                )
            }

            composable(
                route = Screen.Formulario.route,
                arguments = listOf(
                    navArgument("encomendaId") {
                        type = NavType.LongType
                        defaultValue = -1L
                    }
                )
            ) { backStackEntry ->
                val encomendaId = backStackEntry.arguments?.getLong("encomendaId")
                val idOuNull = if (encomendaId != null && encomendaId > 0) encomendaId else null
                val viewModel: FormularioViewModel = viewModel(factory = factory)

                FormularioScreen(
                    viewModel = viewModel,
                    encomendaId = idOuNull,
                    onNavegarVoltar = {
                        navController.popBackStack()
                    }
                )
            }

            composable(
                route = Screen.Detalhes.route,
                arguments = listOf(
                    navArgument("encomendaId") {
                        type = NavType.LongType
                    }
                )
            ) { backStackEntry ->
                val encomendaId = backStackEntry.arguments?.getLong("encomendaId") ?: 0L
                val viewModel: DetalhesViewModel = viewModel(factory = factory)

                DetalhesScreen(
                    viewModel = viewModel,
                    encomendaId = encomendaId,
                    onNavegarVoltar = {
                        navController.popBackStack()
                    },
                    onNavegarEditar = { id ->
                        navController.navigate(Screen.Formulario.criarRota(id))
                    }
                )
            }
        }
    }
}
