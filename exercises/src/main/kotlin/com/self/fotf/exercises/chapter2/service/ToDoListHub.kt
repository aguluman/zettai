package com.self.fotf.exercises.chapter2.service

import com.self.fotf.exercises.chapter2.interfaces.ToDoListUpdatableFetcher
import com.self.fotf.exercises.chapter2.interfaces.ZettaiHub
import com.self.fotf.exercises.chapter2.model.ListName
import com.self.fotf.exercises.chapter2.model.ToDoItem
import com.self.fotf.exercises.chapter2.model.ToDoList
import com.self.fotf.exercises.chapter2.model.User

class ToDoListHub(val fetcher: ToDoListUpdatableFetcher) : ZettaiHub {

    override fun getList(user: User, listName: ListName): ToDoList? =
        fetcher(user, listName)

    override fun addItemToList(
        user: User,
        listName: ListName,
        item: ToDoItem
    ): ToDoList? = fetcher(user, listName)?.run {
        val newList = copy(items = items.replaceItem(item))
        fetcher.assignListToUser(user, newList)
    }

    private fun List<ToDoItem>.replaceItem(item: ToDoItem) = filterNot { it.description == item.description } + item

}