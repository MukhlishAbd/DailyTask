package com.example.dailytask.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.dailytask.model.Task

class TaskViewModel : ViewModel() {

    private val _taskList = mutableStateListOf<Task>()
    val taskList: List<Task> = _taskList

    fun addTask(title: String, description: String) {
        val task = Task(
            id = _taskList.size + 1,
            title = title,
            description = description
        )
        _taskList.add(task)
    }

    fun deleteTask(task: Task) {
        _taskList.remove(task)
    }

    fun toggleTask(task: Task) {
        val index = _taskList.indexOf(task)
        _taskList[index] = task.copy(isDone = !task.isDone)
    }
}