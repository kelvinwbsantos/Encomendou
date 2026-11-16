package com.kwbs.encomendou.ui.screens.inicio

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kwbs.encomendou.data.model.Encomenda
import com.kwbs.encomendou.data.model.StatusEncomenda
import com.kwbs.encomendou.data.repository.EncomendaRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.util.Calendar

data class InicioState(
    val totalEncomendas: Int = 0,
    val totalRecebido: Double = 0.0,
    val totalAReceber: Double = 0.0,
    val totalGeral: Double = 0.0,
    val qtdPendentes: Int = 0,
    val qtdEmProducao: Int = 0,
    val qtdProntas: Int = 0,
    val qtdEntregues: Int = 0,
    val proximasEntregas: List<Encomenda> = emptyList(),
    val carregando: Boolean = true
)

class InicioViewModel(
    private val repository: EncomendaRepository
) : ViewModel() {

    val uiState: StateFlow<InicioState> = repository.getTodasEncomendas()
        .map { lista ->
            val totalEnc = lista.count { it.statusEncomenda != StatusEncomenda.CANCELADA }
            val totalGeral = lista.filter { it.statusEncomenda != StatusEncomenda.CANCELADA }.sumOf { it.valorTotal }
            val totalRecebido = lista.filter { it.statusEncomenda != StatusEncomenda.CANCELADA }.sumOf { it.valorPago }
            val totalAReceber = (totalGeral - totalRecebido).coerceAtLeast(0.0)

            val qtdPendentes = lista.count { it.statusEncomenda == StatusEncomenda.PENDENTE }
            val qtdEmProducao = lista.count { it.statusEncomenda == StatusEncomenda.EM_PRODUCAO }
            val qtdProntas = lista.count { it.statusEncomenda == StatusEncomenda.PRONTA }
            val qtdEntregues = lista.count { it.statusEncomenda == StatusEncomenda.ENTREGUE }

            val hojeZeroHoras = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }.timeInMillis

            val proximas = lista.filter {
                it.statusEncomenda != StatusEncomenda.ENTREGUE &&
                it.statusEncomenda != StatusEncomenda.CANCELADA &&
                it.dataEntregaEpochMillis >= hojeZeroHoras
            }.take(5)

            InicioState(
                totalEncomendas = totalEnc,
                totalRecebido = totalRecebido,
                totalAReceber = totalAReceber,
                totalGeral = totalGeral,
                qtdPendentes = qtdPendentes,
                qtdEmProducao = qtdEmProducao,
                qtdProntas = qtdProntas,
                qtdEntregues = qtdEntregues,
                proximasEntregas = proximas,
                carregando = false
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = InicioState(carregando = true)
        )
}
