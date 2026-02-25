package com.suradi.afl01_tasky.data

import com.suradi.afl01_tasky.ui.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TaskRepository {

    private val defaultTasks = listOf(
        Task(1, "Baca modul MVVM", "Ringkas konsep utama"),
        Task(2, "Implementasi Compose", "Buat UI list + tombol"),
        Task(3, "Pisahkan logika", "Repo dan ViewModel")
    )

    private val _tasks = MutableStateFlow(defaultTasks)
    val tasks: StateFlow<List<Task>> = _tasks

    fun toggleDone(id: Int) {
        _tasks.value = _tasks.value.map {
            if (it.id == id) it.copy(isDone = !it.isDone) else it
        }
    }

    fun deleteTask(id: Int) {
        _tasks.value = _tasks.value.filterNot { it.id == id }
    }

    fun resetToDefault() {
        _tasks.value = defaultTasks
    }
}