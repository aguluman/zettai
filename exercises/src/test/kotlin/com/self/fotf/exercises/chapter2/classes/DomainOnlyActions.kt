package com.self.fotf.exercises.chapter2.classes

import com.self.fotf.exercises.chapter2.interfaces.ZettaiActions
import com.self.fotf.exercises.chapter2.model.ListName
import com.self.fotf.exercises.chapter2.model.ToDoList
import com.self.fotf.exercises.chapter2.model.User
import com.self.fotf.exercises.chapter2.service.ToDoListHub
import com.ubertob.pesticide.core.DdtProtocol
import com.ubertob.pesticide.core.DomainOnly
import com.ubertob.pesticide.core.Ready

class DomainOnlyActions() : ZettaiActions {
    override val protocol: DdtProtocol = DomainOnly
    override fun prepare() = Ready

    private val lists: Map<User, List<ToDoList>> = emptyMap()
    private val hub = ToDoListHub(list)

    override fun getToDoList(user: User, listName: ListName): ToDoList? =
        hub.getList(user, listName)
}