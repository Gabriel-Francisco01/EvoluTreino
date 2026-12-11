package com.example.evolutreino.data.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.evolutreino.data.entity.Exercicio
import kotlinx.coroutines.flow.Flow

@Dao
interface ExercicioDao {
    @Query("SELECT * FROM Exercicio ORDER BY nome ASC")
    fun getAllExercicios(): Flow<List<Exercicio>>

    @Query("SELECT * FROM Exercicio WHERE grupoMuscular = :grupo ORDER BY nome ASC")
    fun getExerciciosPorGrupo(grupo: String): Flow<List<Exercicio>>

    @Query("SELECT * FROM Exercicio WHERE id = :id")
    fun getExercicioPorId(id: Int): Flow<Exercicio?>

    @Insert
    suspend fun insert(exercicio: Exercicio)

    @Update
    suspend fun update(exercicio: Exercicio)

    @Query("DELETE FROM Exercicio WHERE id = :id")
    suspend fun deleteById(id: Int)
}