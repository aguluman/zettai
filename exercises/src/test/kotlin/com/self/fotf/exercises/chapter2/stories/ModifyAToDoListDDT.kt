package com.self.fotf.exercises.chapter2.stories

import com.self.fotf.exercises.chapter2.actors.ToDoListOwner
import com.ubertob.pesticide.core.DDT
import java.time.LocalDate

class ModifyAToDoListDDT : ZettaiDDT(allActions()) {
    val ann by NamedActor(::ToDoListOwner)

    @DDT
    fun `The list owner can add new items`() = ddtScenario {
        setUp {
            ann.`starts with a list`("diy", emptyList())
        }.thenPlay(
            ann.`can add #item to #listname`("paint the shelf", "diy"),
            ann.`can add #item to #listname`("fix the gate", "diy"),
            ann.`can add #item to #listname`("change the lock", "diy"),
            ann.`can see #listname with #itemnames`(
                "diy", listOf(
                    "fix the gate", "paint the shelf", "change the lock"
                )
            )
        )
            .wip(LocalDate.of(2026, 7, 12), "Not Implemented Yet")
    }
}