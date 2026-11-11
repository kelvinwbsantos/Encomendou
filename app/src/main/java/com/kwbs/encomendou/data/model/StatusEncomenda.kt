package com.kwbs.encomendou.data.model

enum class StatusEncomenda(val rotulo: String) {
    PENDENTE("Pendente"),
    EM_PRODUCAO("Em Produção"),
    PRONTA("Pronta para Entrega"),
    ENTREGUE("Entregue"),
    CANCELADA("Cancelada")
}
