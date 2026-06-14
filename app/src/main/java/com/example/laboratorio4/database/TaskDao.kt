package com.example.laboratorio4.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.laboratorio4.model.Task

@Dao
interface TaskDao {

    @Query("SELECT * FROM tasks")
    fun getAllTasks(): List<Task>

    @Insert
    suspend fun insertTask(task: Task)
}