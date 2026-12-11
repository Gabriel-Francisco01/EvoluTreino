package com.example.evolutreino.data.entity
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(foreignKeys = [ ForeignKey(
            entity = Exercicio::class,
            parentColumns = ["id"],
            childColumns = ["exercicioId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("exercicioId")]
)
data class RegistroTreino(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val exercicioId: Int,
    val carga: Double,
    val series: Int,
    val repeticoes: Int,
    val data: Long = System.currentTimeMillis()
)