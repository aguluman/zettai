package com.self.fotf.exercises.chapter2.service

import com.self.fotf.exercises.chapter2.model.ListName
import com.self.fotf.exercises.chapter2.model.ToDoList
import com.self.fotf.exercises.chapter2.model.User

class ToDoListHub(val list: Map<User, List<ToDoList>>) {
    override fun getList(user: User, listName: ListName): ToDoList? =
        list[user]
            ?.firstOrNull { it.listName == listName }
}