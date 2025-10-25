package com.example.database.data.local.entity

//Debemos de revisar que tenemos las dependencias necesarias correctamente
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts")
data class PostEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val content: String
)