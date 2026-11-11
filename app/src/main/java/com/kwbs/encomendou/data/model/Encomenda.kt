package com.kwbs.encomendou.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "encomendas")
data class Encomenda(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nomeCliente: String,
    val telefoneCliente: String = "",
    val descricaoItens: String,
    val categoria: CategoriaProduto = CategoriaProduto.OUTROS,
    val valorTotal: Double,
    val valorPago: Double = 0.0,
    val dataEntregaEpochMillis: Long,
    val horaEntrega: String = "",
    val observacoes: String = "",
    val statusEncomenda: StatusEncomenda = StatusEncomenda.PENDENTE,
    val statusPagamento: StatusPagamento = StatusPagamento.PENDENTE,
    val dataCriacaoEpochMillis: Long = System.currentTimeMillis()
) {
    val valorRestante: Double
        get() = (valorTotal - valorPago).coerceAtLeast(0.0)

    val estaPagaTotalmente: Boolean
        get() = valorPago >= valorTotal && valorTotal > 0
}
