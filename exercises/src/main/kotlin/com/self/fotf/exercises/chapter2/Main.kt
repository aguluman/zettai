package com.self.fotf.exercises.chapter2

import com.self.fotf.exercises.chapter2.enums.ToDoStatus.Done
import com.self.fotf.exercises.chapter2.enums.ToDoStatus.InProgress
import com.self.fotf.exercises.chapter2.model.*
import com.self.fotf.exercises.chapter2.service.ToDoListHub
import com.self.fotf.exercises.chapter2.service.Zettai
import org.http4k.server.Jetty
import org.http4k.server.asServer
import java.time.LocalDate


fun main() {
    val fetcher = ToDoListFetcherFromMap(storeWithExampleData())
    val hub = ToDoListHub(fetcher)

    Zettai(hub).asServer(Jetty(8080)).start()

    println("Server started at http://localhost:8080/todo/chukwuma/book")
}

fun storeWithExampleData(): ToDoListStore = mutableMapOf(
    User("uberto") to
            mutableMapOf(exampleToDoList().listName to exampleToDoList())
)

private fun exampleToDoList(): ToDoList {
    return ToDoList(
        listName = ListName.fromTrusted("book"),
        items = listOf(
            ToDoItem("prepare the diagram", LocalDate.now().plusDays(1), Done),
            ToDoItem("rewrite explanations", LocalDate.now().plusDays(2), InProgress),
            ToDoItem("finish the chapter"),
            ToDoItem("draft next chapter")
        )
    )
}
