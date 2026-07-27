package com.self.fotf.exercises.chapter2.actions

import com.self.fotf.exercises.chapter2.actors.ToDoListOwner
import com.self.fotf.exercises.chapter2.model.ListName
import com.self.fotf.exercises.chapter2.model.ToDoItem
import com.self.fotf.exercises.chapter2.model.ToDoList
import com.self.fotf.exercises.chapter2.model.ToDoListFetcherFromMap
import com.self.fotf.exercises.chapter2.model.User
import com.self.fotf.exercises.chapter2.service.ToDoListHub
import com.self.fotf.exercises.chapter2.service.Zettai
import com.ubertob.pesticide.core.DdtProtocol
import com.ubertob.pesticide.core.DomainSetUp
import com.ubertob.pesticide.core.Http
import com.ubertob.pesticide.core.Ready
import org.http4k.client.JettyClient
import org.http4k.core.Method
import org.http4k.core.Request
import org.http4k.core.Response
import org.http4k.core.Status
import org.http4k.core.body.Form
import org.http4k.core.body.toBody
import org.http4k.server.Jetty
import org.http4k.server.asServer
import strikt.api.expectThat
import strikt.assertions.isEqualTo

class HttpActions(env: String = "local") : ZettaiActions {

    override val protocol: DdtProtocol = Http(env)

    private val fetcher = ToDoListFetcherFromMap(mutableMapOf())
    private val hub = ToDoListHub(fetcher)

    val zettaiPort = 8000
    val server = Zettai(hub).asServer(Jetty(zettaiPort))
    val client = JettyClient()

    override fun prepare(): DomainSetUp {
        server.start()
        return Ready
    }

    override fun tearDown(): HttpActions =
        also { server.stop() }

    private fun callZettai(method: Method, path: String): Response =
        client(
            log(
                Request.Companion(
                    method,
                    "https://localhost:$zettaiPort/$path"
                )
            )
        )

    override fun ToDoListOwner.`starts with a list`(
        listName: String,
        items: List<String>
    ) {
        fetcher.assignListToUser(
            user,
            ToDoList(ListName.fromUntrustedOrThrow(listName), items.map { ToDoItem(it) })
        )
    }

    override fun getToDoList(user: User, listName: ListName): ToDoList? {
        TODO("Not yet implemented")
    }

    override fun addListItem(user: User, listName: ListName, item: ToDoItem) {
        val response = submitToZettai(
            todoListUrl(user, listName),
            listOf(
                "itemname" to item.description,
                "itemdue" to item.dueDate?.toString()
            )
        )
        expectThat(response.status).isEqualTo(Status.SEE_OTHER)
    }

    private fun submitToZettai(path: String, webForm: Form): Response =
        client(
            log(
                Request.Companion(
                    Method.POST,
                    "http://localhost:$zettaiPort/$path"
                )
                    .body(webForm.toBody())
            )
        )

    private fun todoListUrl(user: User, listName: ListName) =
        "todo/${user.name}/${listName.name}"

    fun <T> log(something: T): T {
        println("--- $something")
        return something
    }
}