package com.self.fotf.exercises.chapter2.model

import com.self.fotf.exercises.chapter2.enums.ToDoStatus
import java.time.LocalDate

data class ToDoItem(
    val description: String,
    val dueDate: LocalDate? = null,
    val status: ToDoStatus = ToDoStatus.Todo
)
