package com.self.fotf.exercises.chapter2.interfaces

import com.self.fotf.exercises.chapter2.model.ToDoList

interface Actions {
    fun getToDoList(user: String, listName: String): ToDoList
}
