package com.kwbs.encomendou.ui.screens.detalhes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kwbs.encomendou.data.model.Encomenda
import com.kwbs.encomendou.data.model.StatusEncomenda
import com.kwbs.encomendou.data.model.StatusPagamento
import com.kwbs.encomendou.data.repository.EncomendaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DetalhesState(
    val encomenda: Encomenda? = null,
    val carregando: Boolean = true,
    val deletadoComSucesso: Boolean = false
)

class DetalhesViewModel(
    private val repository: EncomendaRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetalhesState())
    val uiState: StateFlow<DetalhesState> = _uiState.asStateFlow()

    fun carregarEncomenda(id: Long) {
        viewModelScope.launch {
            _uiState.update { it.copy(carregando = true) }
            repository.getEncomendaPorId(id).collect { encomenda ->
                _uiState.update {
                    it.copy(
                        encomenda = encomenda,
                        carregando = false
                    )
                }
            }
        }
    }

    fun atualizarStatusEncomenda(novoStatus: StatusEncomenda) {
        val encomendaAtual = _uiState.value.encomenda ?: return
        viewModelScope.launch {
            val atualizada = encomendaAtual.copy(statusEncomenda = novoStatus)
            repository.atualizarEncomenda(atualizada)
        }
    }

    fun registrarPagamentoIntegral() {
        val encomendaAtual = _uiState.value.encomenda ?: return
        viewModelScope.launch {
            val atualizada = encomendaAtual.copy(
                valorPago = encomendaAtual.valorTotal,
                statusPagamento = StatusPagamento.PAGO_TOTAL
            )
            repository.atualizarEncomenda(atualizada)
        }
    }

    fun deletarEncomenda() {
        val encomendaAtual = _uiState.value.encomenda ?: return
        viewModelScope.launch {
            repository.deletarEncomenda(encomendaAtual)
            _uiState.update { it.copy(deletadoComSucesso = true) }
        }
    }
}
