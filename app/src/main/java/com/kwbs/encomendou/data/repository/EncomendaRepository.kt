package com.kwbs.encomendou.data.repository

import com.kwbs.encomendou.data.dao.EncomendaDao
import com.kwbs.encomendou.data.model.Encomenda
import com.kwbs.encomendou.data.model.StatusEncomenda
import kotlinx.coroutines.flow.Flow

class EncomendaRepository(private val encomendaDao: EncomendaDao) {

    fun getTodasEncomendas(): Flow<List<Encomenda>> = encomendaDao.getTodasEncomendas()

    fun getEncomendaPorId(id: Long): Flow<Encomenda?> = encomendaDao.getEncomendaPorId(id)

    suspend fun getEncomendaPorIdDireto(id: Long): Encomenda? = encomendaDao.getEncomendaPorIdDireto(id)

    fun getEncomendasPorStatus(status: StatusEncomenda): Flow<List<Encomenda>> =
        encomendaDao.getEncomendasPorStatus(status)

    fun buscarEncomendas(query: String): Flow<List<Encomenda>> =
        encomendaDao.buscarEncomendas(query)

    suspend fun salvarEncomenda(encomenda: Encomenda): Long =
        encomendaDao.salvarEncomenda(encomenda)

    suspend fun atualizarEncomenda(encomenda: Encomenda) =
        encomendaDao.atualizarEncomenda(encomenda)

    suspend fun deletarEncomenda(encomenda: Encomenda) =
        encomendaDao.deletarEncomenda(encomenda)

    suspend fun deletarPorId(id: Long) =
        encomendaDao.deletarPorId(id)
}
