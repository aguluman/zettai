package com.self.fotf.exercises.chapter2.actors

data class ToDoListOwner(override val name: String) {
    DdtActor<ZettaiActions>
}