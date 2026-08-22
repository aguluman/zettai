package com.self.fotf.exercises.chapter2

import com.self.fotf.exercises.chapter2.helpers.randomToDoList
import com.self.fotf.exercises.chapter2.helpers.randomUser
import com.self.fotf.exercises.chapter2.model.ToDoListFetcherFromMap
import com.self.fotf.exercises.chapter2.model.ToDoListStore
import com.self.fotf.exercises.chapter2.service.ToDoListHub
import org.junit.jupiter.api.Test
import strikt.api.expectThat
import strikt.assertions.isEqualTo

class ToDoListHubTest {
    fun emptyStore(): ToDoListStore = mutableMapOf()
    val fetcher = ToDoListFetcherFromMap(emptyStore())
    val hub = ToDoListHub(fetcher)

    @Test
    fun `get list by user and name`() {
        repeat(10) {
            val user = randomUser()
            val list = randomToDoList()

            fetcher.assignListToUser(user, list)
            val myList = hub.getList(user, list.listName)

            expectThat(myList).isEqualTo(list)
        }
    }
}
