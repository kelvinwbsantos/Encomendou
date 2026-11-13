package com.kwbs.encomendou.ui.screens.formulario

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

data class FormularioState(
    val encomendaId: Long? = null,
    val nomeCliente: String = "",
    val telefoneCliente: String = "",
    val descricaoItens: String = "",
    val valorTotal: String = "",
    val valorPago: String = "",
    val dataEntregaEpochMillis: Long = System.currentTimeMillis(),
    val horaEntrega: String = "",
    val observacoes: String = "",
    val statusEncomenda: StatusEncomenda = StatusEncomenda.PENDENTE,
    val statusPagamento: StatusPagamento = StatusPagamento.PENDENTE,
    val erroNomeCliente: String? = null,
    val erroDescricaoItens: String? = null,
    val erroValorTotal: String? = null,
    val salvoComSucesso: Boolean = false,
    val carregando: Boolean = false
)

class FormularioViewModel(
    private val repository: EncomendaRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(FormularioState())
    val uiState: StateFlow<FormularioState> = _uiState.asStateFlow()

    fun carregarEncomenda(id: Long) {
        if (id <= 0) return
        viewModelScope.launch {
            _uiState.update { it.copy(carregando = true) }
            val encomenda = repository.getEncomendaPorIdDireto(id)
            if (encomenda != null) {
                _uiState.update {
                    it.copy(
                        encomendaId = encomenda.id,
                        nomeCliente = encomenda.nomeCliente,
                        telefoneCliente = encomenda.telefoneCliente,
                        descricaoItens = encomenda.descricaoItens,
                        valorTotal = if (encomenda.valorTotal > 0) encomenda.valorTotal.toString() else "",
                        valorPago = if (encomenda.valorPago > 0) encomenda.valorPago.toString() else "",
                        dataEntregaEpochMillis = encomenda.dataEntregaEpochMillis,
                        horaEntrega = encomenda.horaEntrega,
                        observacoes = encomenda.observacoes,
                        statusEncomenda = encomenda.statusEncomenda,
                        statusPagamento = encomenda.statusPagamento,
                        carregando = false
                    )
                }
            } else {
                _uiState.update { it.copy(carregando = false) }
            }
        }
    }

    fun onNomeClienteChange(value: String) {
        _uiState.update { it.copy(nomeCliente = value, erroNomeCliente = null) }
    }

    fun onTelefoneClienteChange(value: String) {
        _uiState.update { it.copy(telefoneCliente = value) }
    }

    fun onDescricaoItensChange(value: String) {
        _uiState.update { it.copy(descricaoItens = value, erroDescricaoItens = null) }
    }

    fun onValorTotalChange(value: String) {
        _uiState.update { it.copy(valorTotal = value, erroValorTotal = null) }
    }

    fun onValorPagoChange(value: String) {
        _uiState.update { it.copy(valorPago = value) }
    }

    fun onDataEntregaChange(epochMillis: Long) {
        _uiState.update { it.copy(dataEntregaEpochMillis = epochMillis) }
    }

    fun onHoraEntregaChange(hora: String) {
        _uiState.update { it.copy(horaEntrega = hora) }
    }

    fun onObservacoesChange(value: String) {
        _uiState.update { it.copy(observacoes = value) }
    }

    fun onStatusEncomendaChange(status: StatusEncomenda) {
        _uiState.update { it.copy(statusEncomenda = status) }
    }

    fun onStatusPagamentoChange(status: StatusPagamento) {
        _uiState.update { it.copy(statusPagamento = status) }
    }

    fun salvarEncomenda() {
        val state = _uiState.value
        var temErro = false

        var erroNome: String? = null
        if (state.nomeCliente.isBlank()) {
            erroNome = "Informe o nome do cliente"
            temErro = true
        }

        var erroDescricao: String? = null
        if (state.descricaoItens.isBlank()) {
            erroDescricao = "Descreva os itens ou produtos da encomenda"
            temErro = true
        }

        var erroValor: String? = null
        val valorTotalDouble = state.valorTotal.replace(",", ".").toDoubleOrNull()
        if (valorTotalDouble == null || valorTotalDouble <= 0.0) {
            erroValor = "Informe um valor total válido (ex: 150.00)"
            temErro = true
        }

        if (temErro) {
            _uiState.update {
                it.copy(
                    erroNomeCliente = erroNome,
                    erroDescricaoItens = erroDescricao,
                    erroValorTotal = erroValor
                )
            }
            return
        }

        val valorPagoDouble = state.valorPago.replace(",", ".").toDoubleOrNull() ?: 0.0

        val statusPagamentoFinal = when {
            valorTotalDouble != null && valorTotalDouble > 0 && valorPagoDouble >= valorTotalDouble -> StatusPagamento.PAGO_TOTAL
            valorPagoDouble > 0.0 -> StatusPagamento.SINAL_PAGO
            else -> state.statusPagamento
        }

        val encomenda = Encomenda(
            id = state.encomendaId ?: 0,
            nomeCliente = state.nomeCliente.trim(),
            telefoneCliente = state.telefoneCliente.trim(),
            descricaoItens = state.descricaoItens.trim(),
            valorTotal = valorTotalDouble ?: 0.0,
            valorPago = valorPagoDouble,
            dataEntregaEpochMillis = state.dataEntregaEpochMillis,
            horaEntrega = state.horaEntrega.trim(),
            observacoes = state.observacoes.trim(),
            statusEncomenda = state.statusEncomenda,
            statusPagamento = statusPagamentoFinal
        )

        viewModelScope.launch {
            if (encomenda.id == 0L) {
                repository.salvarEncomenda(encomenda)
            } else {
                repository.atualizarEncomenda(encomenda)
            }
            _uiState.update { it.copy(salvoComSucesso = true) }
        }
    }
}
