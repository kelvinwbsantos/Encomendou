package com.kwbs.encomendou.data.database

import androidx.room.TypeConverter
import com.kwbs.encomendou.data.model.CategoriaProduto
import com.kwbs.encomendou.data.model.StatusEncomenda
import com.kwbs.encomendou.data.model.StatusPagamento

class Converters {
    @TypeConverter
    fun fromStatusEncomenda(value: StatusEncomenda?): String {
        return value?.name ?: StatusEncomenda.PENDENTE.name
    }

    @TypeConverter
    fun toStatusEncomenda(value: String?): StatusEncomenda {
        return try {
            value?.let { StatusEncomenda.valueOf(it) } ?: StatusEncomenda.PENDENTE
        } catch (e: Exception) {
            StatusEncomenda.PENDENTE
        }
    }

    @TypeConverter
    fun fromStatusPagamento(value: StatusPagamento?): String {
        return value?.name ?: StatusPagamento.PENDENTE.name
    }

    @TypeConverter
    fun toStatusPagamento(value: String?): StatusPagamento {
        return try {
            value?.let { StatusPagamento.valueOf(it) } ?: StatusPagamento.PENDENTE
        } catch (e: Exception) {
            StatusPagamento.PENDENTE
        }
    }

    @TypeConverter
    fun fromCategoriaProduto(value: CategoriaProduto?): String {
        return value?.name ?: CategoriaProduto.OUTROS.name
    }

    @TypeConverter
    fun toCategoriaProduto(value: String?): CategoriaProduto {
        return try {
            value?.let { CategoriaProduto.valueOf(it) } ?: CategoriaProduto.OUTROS
        } catch (e: Exception) {
            CategoriaProduto.OUTROS
        }
    }
}
