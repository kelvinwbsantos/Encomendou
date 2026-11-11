package com.kwbs.encomendou.data.model

enum class StatusPagamento(val rotulo: String) {
    PENDENTE("Pendente"),
    SINAL_PAGO("Sinal Pago"),
    PAGO_TOTAL("Pago Integralmente")
}
