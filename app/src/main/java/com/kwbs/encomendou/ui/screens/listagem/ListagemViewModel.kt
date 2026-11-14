package com.kwbs.encomendou.ui.screens.listagem

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kwbs.encomendou.data.model.Encomenda
import com.kwbs.encomendou.data.model.StatusEncomenda
import com.kwbs.encomendou.data.repository.EncomendaRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn

data class ListagemState(
    val query: String = "",
    val statusFiltro: StatusEncomenda? = null,
    val encomendas: List<Encomenda> = emptyList(),
    val carregando: Boolean = true
)

class ListagemViewModel(
    private val repository: EncomendaRepository
) : ViewModel() {

    private val _query = MutableStateFlow("")
    private val _statusFiltro = MutableStateFlow<StatusEncomenda?>(null)

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<ListagemState> = combine(
        _query,
        _statusFiltro
    ) { query, status ->
        query to status
    }.flatMapLatest { (query, status) ->
        val flow = if (query.isNotBlank()) {
            repository.buscarEncomendas(query.trim())
        } else if (status != null) {
            repository.getEncomendasPorStatus(status)
        } else {
            repository.getTodasEncomendas()
        }

        flow.combine(_query) { lista, currentQuery ->
            val listaFiltrada = if (status != null && currentQuery.isNotBlank()) {
                lista.filter { it.statusEncomenda == status }
            } else {
                lista
            }

            ListagemState(
                query = currentQuery,
                statusFiltro = status,
                encomendas = listaFiltrada,
                carregando = false
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ListagemState(carregando = true)
    )

    fun onQueryChange(newQuery: String) {
        _query.value = newQuery
    }

    fun onStatusFiltroSelect(status: StatusEncomenda?) {
        _statusFiltro.value = if (_statusFiltro.value == status) null else status
    }
}
