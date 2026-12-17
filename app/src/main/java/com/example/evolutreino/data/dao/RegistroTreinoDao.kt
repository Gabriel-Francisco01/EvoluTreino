package com.example.evolutreino.data.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.evolutreino.data.entity.RegistroTreino
import kotlinx.coroutines.flow.Flow

@Dao
interface RegistroTreinoDao {
    @Query("SELECT * FROM RegistroTreino " +
            "WHERE exercicioId = :exercicioId " +
            "ORDER BY data DESC, id DESC")
    fun getRegistrosPorExercicio(exercicioId: Int): Flow<List<RegistroTreino>>

    @Insert
    suspend fun insert(registro: RegistroTreino)

    @Update
    suspend fun update(registro: RegistroTreino)

    @Query("DELETE FROM RegistroTreino WHERE id = :id")
    suspend fun deleteById(id: Int)
}