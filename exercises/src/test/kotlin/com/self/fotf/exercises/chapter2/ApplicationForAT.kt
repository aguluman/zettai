package com.self.fotf.exercises.chapter2

import com.self.fotf.exercises.chapter2.interfaces.Action
import com.self.fotf.exercises.chapter2.model.ListName
import com.self.fotf.exercises.chapter2.model.ToDoItem
import com.self.fotf.exercises.chapter2.model.ToDoList
import org.http4k.core.HttpHandler
import org.http4k.core.Method
import org.http4k.core.Request
import org.http4k.core.Status
import org.junit.jupiter.api.fail

typealias Step = Action.() -> Unit

class ApplicationForAT(val client: HttpHandler, val server: AutoCloseable) : Action {

    override fun getToDoList(user: String, listName: String): ToDoList {
        val request = Request(Method.GET, "/todo/$user/$listName")
        val response = client(request)

        return if (response.status == Status.OK)
            parseResponse(response.bodyString())
        else
            fail(response.toMessage())
    }

    fun runScenario(vararg steps: Step) {
        server.use {
            steps.onEach { step -> step(this) }
        }
    }

    private fun parseResponse(html: String): ToDoList {
        val nameRegex = "<h2>.*<".toRegex()
        val listName = ListName(extractListName(nameRegex, html))
        val itemsRegex = "<td>.*?<".toRegex()
        val items = itemsRegex.findAll(html)
            .map { ToDoItem(extractItemDesc(it)) }.toList()
        return ToDoList(listName, items)
    }

    private fun extractListName(nameRegex: Regex, html: String): String =
        nameRegex.find(html)?.value
            ?.substringAfter("<h2>")
            ?.dropLast(1)
            .orEmpty()

    private fun extractItemDesc(matchResult: MatchResult): String =
        matchResult.value.substringAfter("<td>").dropLast(1)

}