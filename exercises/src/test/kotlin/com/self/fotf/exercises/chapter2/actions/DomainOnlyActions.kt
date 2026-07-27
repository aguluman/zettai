package com.self.fotf.exercises.chapter2.actions

import com.self.fotf.exercises.chapter2.actors.ToDoListOwner
import com.self.fotf.exercises.chapter2.model.ListName
import com.self.fotf.exercises.chapter2.model.ToDoItem
import com.self.fotf.exercises.chapter2.model.ToDoList
import com.self.fotf.exercises.chapter2.model.ToDoListFetcherFromMap
import com.self.fotf.exercises.chapter2.model.ToDoListStore
import com.self.fotf.exercises.chapter2.model.User
import com.self.fotf.exercises.chapter2.service.ToDoListHub
import com.ubertob.pesticide.core.DdtProtocol
import com.ubertob.pesticide.core.DomainOnly
import com.ubertob.pesticide.core.Ready

class DomainOnlyActions() : ZettaiActions {
    override val protocol: DdtProtocol = DomainOnly
    override fun prepare() = Ready

    private val store: ToDoListStore = mutableMapOf()
    private val fetcher = ToDoListFetcherFromMap(store)

    private val hub = ToDoListHub(fetcher)
    override fun ToDoListOwner.`starts with a list`(
        listName: String,
        items: List<String>
    ) {
        val newList = ToDoList.build(listName, items)
        fetcher.assignListToUser(user, newList)
    }

    override fun getToDoList(user: User, listName: ListName): ToDoList? =
        hub.getList(user, listName)

    override fun addListItem(
        user: User,
        listName: ListName,
        item: ToDoItem
    ) {
        hub.addItemToList(user, listName, item)
    }

}