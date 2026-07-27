package com.self.fotf.exercises.chapter2.helpers

import com.self.fotf.exercises.chapter2.enums.ToDoStatus
import com.self.fotf.exercises.chapter2.model.ListName
import com.self.fotf.exercises.chapter2.model.ToDoItem
import com.self.fotf.exercises.chapter2.model.ToDoList
import com.self.fotf.exercises.chapter2.model.ToDoListStore
import com.self.fotf.exercises.chapter2.model.User
import java.util.Locale.getDefault
import kotlin.random.Random.Default.nextInt


fun emptyStore(): ToDoListStore = mutableMapOf()

fun usersGenerator(): Sequence<User> = generateSequence {
    randomUser()
}

fun randomUser() = User.fromTrusted(randomString(
    lowercase,
    3,
    6).replaceFirstChar {
    if (it.isLowerCase()) it.titlecase(
        getDefault()
    ) else it.toString()
})

fun itemsGenerator(): Sequence<ToDoItem> = generateSequence {
    randomItem()
}

fun randomItem() = ToDoItem(
    randomString(
        lowercase + digits,
        5, 20),
    null,
    ToDoStatus.Todo)


fun toDoListsGenerator(): Sequence<ToDoList> = generateSequence {
    randomToDoList()
}

fun randomToDoList(): ToDoList = ToDoList(
    randomListName(),
    itemsGenerator().take(nextInt(5) + 1).toList()
)


fun randomListName(): ListName = ListName.fromTrusted(
    randomString(
        lowercase,
        3,
        6))