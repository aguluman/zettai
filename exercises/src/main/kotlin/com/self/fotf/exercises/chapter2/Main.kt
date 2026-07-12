package com.self.fotf.exercises.chapter2

import com.self.fotf.exercises.chapter2.model.ListName
import com.self.fotf.exercises.chapter2.model.ToDoItem
import com.self.fotf.exercises.chapter2.model.ToDoList
import com.self.fotf.exercises.chapter2.model.User
import com.self.fotf.exercises.chapter2.service.Zettai
import org.http4k.core.HttpHandler
import org.http4k.server.Jetty
import org.http4k.server.asServer

fun main() {
    val items = listOf("write chapter", "insert code", "draw diagrams")
    val toDoList = ToDoList(ListName("book"), items.map(::ToDoItem))
    val lists = mapOf(User("chukwuma") to listOf(toDoList))

    val app: HttpHandler = Zettai(lists)
    app.asServer(Jetty(8080)).start()

    println("Server started at http://localhost:8080/todo/chukwuma/book")
}