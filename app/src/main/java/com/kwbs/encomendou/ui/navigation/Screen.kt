package com.kwbs.encomendou.ui.navigation

sealed class Screen(val route: String) {
    object Inicio : Screen("inicio")
    object Listagem : Screen("listagem")
    object Formulario : Screen("formulario?encomendaId={encomendaId}") {
        fun criarRota(encomendaId: Long? = null): String {
            return if (encomendaId != null && encomendaId > 0) {
                "formulario?encomendaId=$encomendaId"
            } else {
                "formulario"
            }
        }
    }
    object Detalhes : Screen("detalhes/{encomendaId}") {
        fun criarRota(encomendaId: Long): String = "detalhes/$encomendaId"
    }
}
