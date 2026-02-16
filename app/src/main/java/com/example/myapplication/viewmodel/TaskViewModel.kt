package com.example.myapplication.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.Task

class TaskViewModel : ViewModel() {

    private val _tasks = MutableLiveData<List<Task>>()
    val tasks: LiveData<List<Task>> = _tasks

    private val taskList = mutableListOf<Task>()
    private var idCounter = 0

    fun addTask() {
        taskList.add(Task(++idCounter, "Task $idCounter"))
        _tasks.value = taskList.toList() // КОПИЯ!
    }

    fun removeTask(position: Int) {
        if (position in taskList.indices) {
            taskList.removeAt(position)
            _tasks.value = taskList.toList()
        }
    }

    fun updateTask(position: Int) {
        val old = taskList[position]
        taskList[position] =
            old.copy(title = "Updated ${old.title}")
        _tasks.value = taskList.toList()
    }
    fun updateTask(position: Int, newTitle: String) {
        if (position in taskList.indices) {
            val old = taskList[position]
            taskList[position] = old.copy(title = newTitle)
            _tasks.value = taskList.toList()
        }
    }

}
