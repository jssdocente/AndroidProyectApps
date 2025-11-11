package com.pmdm.BaseApps.TaskMaster.ui.model

// Un modelo de datos simple para representar una tarea.
data class Task(
    val id: Int,
    val title: String,
    var isCompleted: Boolean
)
