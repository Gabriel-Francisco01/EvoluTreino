package com.example.evolutreino.data.entity
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Exercicio(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nome: String,
    val grupoMuscular: String
)