package com.example.evolutreino.data.database
import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.evolutreino.data.dao.ExercicioDao
import com.example.evolutreino.data.dao.RegistroTreinoDao
import com.example.evolutreino.data.entity.Exercicio
import com.example.evolutreino.data.entity.RegistroTreino

@Database(
    entities = [Exercicio::class, RegistroTreino::class],
    version = 1,
    exportSchema = false
)
abstract class EvoluTreinoDatabase : RoomDatabase() {

    abstract fun exercicioDao(): ExercicioDao

    abstract fun registroTreinoDao(): RegistroTreinoDao
}