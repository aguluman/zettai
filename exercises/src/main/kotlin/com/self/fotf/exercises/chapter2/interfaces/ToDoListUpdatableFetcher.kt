package com.self.fotf.exercises.chapter2.interfaces

import com.self.fotf.exercises.chapter2.model.ListName
import com.self.fotf.exercises.chapter2.model.ToDoList
import com.self.fotf.exercises.chapter2.model.ToDoListFetcher
import com.self.fotf.exercises.chapter2.model.User

interface ToDoListUpdatableFetcher : ToDoListFetcher {

    override fun invoke(user: User, listName: ListName): ToDoList?

    fun assignListToUser(user: User, list: ToDoList): ToDoList?

}