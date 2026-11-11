package com.kwbs.encomendou.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.kwbs.encomendou.data.model.Encomenda
import com.kwbs.encomendou.data.model.StatusEncomenda
import kotlinx.coroutines.flow.Flow

@Dao
interface EncomendaDao {

    @Query("SELECT * FROM encomendas ORDER BY dataEntregaEpochMillis ASC")
    fun getTodasEncomendas(): Flow<List<Encomenda>>

    @Query("SELECT * FROM encomendas WHERE id = :id")
    fun getEncomendaPorId(id: Long): Flow<Encomenda?>

    @Query("SELECT * FROM encomendas WHERE id = :id")
    suspend fun getEncomendaPorIdDireto(id: Long): Encomenda?

    @Query("SELECT * FROM encomendas WHERE statusEncomenda = :status ORDER BY dataEntregaEpochMillis ASC")
    fun getEncomendasPorStatus(status: StatusEncomenda): Flow<List<Encomenda>>

    @Query("SELECT * FROM encomendas WHERE nomeCliente LIKE '%' || :query || '%' OR descricaoItens LIKE '%' || :query || '%' ORDER BY dataEntregaEpochMillis ASC")
    fun buscarEncomendas(query: String): Flow<List<Encomenda>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun salvarEncomenda(encomenda: Encomenda): Long

    @Update
    suspend fun atualizarEncomenda(encomenda: Encomenda)

    @Delete
    suspend fun deletarEncomenda(encomenda: Encomenda)

    @Query("DELETE FROM encomendas WHERE id = :id")
    suspend fun deletarPorId(id: Long)
}
