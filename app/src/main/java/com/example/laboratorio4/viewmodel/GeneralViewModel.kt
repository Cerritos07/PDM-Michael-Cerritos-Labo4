package com.example.laboratorio4.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import com.example.laboratorio4.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject

class GeneralViewModel : ViewModel() {

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks = _tasks.asStateFlow()

    private val PREF_NAME = "tasks_prefs"
    private val KEY_TASKS = "tasks_list"

    fun loadTasks(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_TASKS, null)

        val list = mutableListOf<Task>()

        if (json != null) {
            val jsonArray = JSONArray(json)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                list.add(
                    Task(
                        title = obj.getString("title"),
                        description = obj.getString("description"),
                        endDate = obj.getString("date")
                    )
                )
            }
        }

        _tasks.value = list
    }

    fun addTask(task: Task, context: Context) {
        val currentList = _tasks.value.toMutableList()
        currentList.add(task)
        _tasks.value = currentList

        saveTasks(context)
    }

    //eliminar tarea
    fun deleteTask(task: Task, context: Context) {
        val updatedList = _tasks.value.toMutableList()
        updatedList.remove(task)
        _tasks.value = updatedList

        saveTasks(context)
    }

    private fun saveTasks(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val editor = prefs.edit()

        val jsonArray = JSONArray()

        for (task in _tasks.value) {
            val obj = JSONObject()
            obj.put("title", task.title)
            obj.put("description", task.description)
            obj.put("date", task.endDate)
            jsonArray.put(obj)
        }

        editor.putString(KEY_TASKS, jsonArray.toString())
        editor.apply()
    }
}