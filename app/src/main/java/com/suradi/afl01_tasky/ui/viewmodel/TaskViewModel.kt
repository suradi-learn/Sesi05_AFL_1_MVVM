package com.suradi.afl01_tasky.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.suradi.afl01_tasky.data.TaskRepository
import com.suradi.afl01_tasky.ui.model.Task
import kotlinx.coroutines.flow.StateFlow

class TaskViewModel: ViewModel() {

    private val repo = TaskRepository()

    val tasks: StateFlow<List<Task>> = repo.tasks

    fun toggleDone(id: Int) = repo.toggleDone(id)
    fun deleteTask(id: Int) = repo.deleteTask(id)
    fun resetToDefault() = repo.resetToDefault()
}