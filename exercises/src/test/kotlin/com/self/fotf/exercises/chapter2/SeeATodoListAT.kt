package com.self.fotf.exercises.chapter2

import com.self.fotf.exercises.chapter2.interfaces.ZettaiHub
import com.self.fotf.exercises.chapter2.model.User
import org.junit.jupiter.api.Test
import strikt.api.expectThat
import strikt.assertions.isEqualTo

class SeeATodoListAT {
    val frank = ToDoListOwner("Frank")
    val shoppingItems = listOf("carrots", "apples", "milk")
    val frankList = createList("shopping", shoppingItems)

    val bob = ToDoListOwner("Bob")
    val gardenItems = listOf("fix the fence", "mowing the lawn")
    val bobList = createList("gardening", gardenItems)

    val lists = mapOf(
        frank.asUser() to listOf(frankList),
        bob.asUser() to listOf(bobList)
    )

    fun ToDoListOwner.asUser(): User = User(name)

    @Test
    fun `List owners can see their lists`() {
        val app = startTheApplication(lists)

        app.runScenario (
            frank.canSeeTheList("shopping", shoppingItems),
            bob.canSeeTheList("gardening", gardenItems)
        )
    }

    @Test
    fun `Only owners can see their list`() {
        val app = startTheApplication(lists)

        app.runScenario (
            frank.canNotSeeTheList("gardening"),
            bob.canNotSeeTheList("shopping")
        )
    }

    @Test
    fun `get list by user and name`() {
        val hub = ZettaiHub(listMap)

        val myList = hub.getList(user, list.listName)
        expectThat(myList).isEqualTo(list)
    }
}