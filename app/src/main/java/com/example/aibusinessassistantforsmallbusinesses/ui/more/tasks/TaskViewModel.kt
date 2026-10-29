package com.example.aibusinessassistantforsmallbusinesses.ui.more.tasks

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.aibusinessassistantforsmallbusinesses.data.local.ParchxaDatabase
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.TaskEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.TaskPriority
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

@OptIn(ExperimentalCoroutinesApi::class)
class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val taskDao = ParchxaDatabase.getDatabase(application).taskDao()

    val showCompletedOnly = MutableStateFlow<Boolean?>(null)

    val tasks: StateFlow<List<TaskEntity>>

    init {
        tasks = showCompletedOnly
            .flatMapLatest { isComp ->
                if (isComp == null) {
                    taskDao.getAllTasks()
                } else {
                    taskDao.getAllTasks().map { list -> list.filter { it.isCompleted == isComp } }
                }
            }
            .flowOn(Dispatchers.IO)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = emptyList()
            )
    }

    fun addTask(title: String, description: String, dueDate: String, priority: TaskPriority) {
        viewModelScope.launch(Dispatchers.IO) {
            val task = TaskEntity(
                id = "task-" + UUID.randomUUID().toString().take(8),
                title = title,
                description = description,
                dueDate = dueDate,
                priority = priority
            )
            taskDao.insertTask(task)
        }
    }

    fun toggleTaskCompletion(task: TaskEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            taskDao.updateTask(task.copy(isCompleted = !task.isCompleted))
        }
    }

    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            taskDao.deleteTask(task)
        }
    }
}
