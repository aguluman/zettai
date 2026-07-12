package com.self.fotf.exercises.chapter2.interfaces

import com.self.fotf.exercises.chapter2.model.ListName
import com.self.fotf.exercises.chapter2.model.ToDoList
import com.self.fotf.exercises.chapter2.model.User
import com.ubertob.pesticide.core.DdtActions
import com.ubertob.pesticide.core.DdtProtocol

interface ZettaiActions  : DdtActions<DdtProtocol> {
    fun getToDoList(user: User, listName: ListName): ToDoList?
}
