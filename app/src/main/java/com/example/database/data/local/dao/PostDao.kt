package com.example.database.data.local.dao


import androidx.room.*
import com.example.database.data.local.entity.PostEntity

@Dao
interface PostDao {
    @Query("SELECT * FROM posts ORDER BY id DESC")
    suspend fun getAll(): List<PostEntity>;
    @Insert
    suspend fun insert(post: PostEntity)
    @Delete
    suspend fun delete(post: PostEntity)
}