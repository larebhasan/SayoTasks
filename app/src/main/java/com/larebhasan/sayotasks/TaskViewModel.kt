package com.larebhasan.sayotasks

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch


class TaskViewModel(private val taskDao: TaskDao): ViewModel() {

    private val _taskList = MutableLiveData<MutableList<Task>>(mutableListOf())
    val taskList: LiveData<MutableList<Task>> get() = _taskList


     fun addTasks(task: Task){
        viewModelScope.launch {
            taskDao.insertTask(task)
            val updatedTasks = taskDao.getAllTasks()
            _taskList.value = updatedTasks.toMutableList()
        }
    }

    init {
        loadTasks()
    }

    private fun loadTasks() {
        viewModelScope.launch{
            val tasksFromDb = taskDao.getAllTasks()
            _taskList.value = tasksFromDb.toMutableList()
        }
    }

    fun deleteTask(task: Task){
        viewModelScope.launch {
            taskDao.deleteTask(task)
            val updatedTask = taskDao.getAllTasks()
            _taskList.value = updatedTask.toMutableList()
        }
    }


}








