package com.kwbs.encomendou.ui.util

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.kwbs.encomendou.data.repository.EncomendaRepository
import com.kwbs.encomendou.ui.screens.detalhes.DetalhesViewModel
import com.kwbs.encomendou.ui.screens.formulario.FormularioViewModel
import com.kwbs.encomendou.ui.screens.inicio.InicioViewModel
import com.kwbs.encomendou.ui.screens.listagem.ListagemViewModel

class AppViewModelFactory(
    private val repository: EncomendaRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(InicioViewModel::class.java) -> {
                InicioViewModel(repository) as T
            }
            modelClass.isAssignableFrom(ListagemViewModel::class.java) -> {
                ListagemViewModel(repository) as T
            }
            modelClass.isAssignableFrom(FormularioViewModel::class.java) -> {
                FormularioViewModel(repository) as T
            }
            modelClass.isAssignableFrom(DetalhesViewModel::class.java) -> {
                DetalhesViewModel(repository) as T
            }
            else -> throw IllegalArgumentException("ViewModel desconhecida: ${modelClass.name}")
        }
    }
}
