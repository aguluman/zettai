package com.self.fotf.exercises.chapter2.model

typealias ToDoListMap = Map<User, Map<ListName, ToDoList>>

fun mapFetcher(
    map: ToDoListMap,
    user: User,
    list: ListName
): ToDoList? =
    map[user]?.get(list)