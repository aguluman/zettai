package com.self.fotf.exercises.chapter2.classes

import com.self.fotf.exercises.chapter2.interfaces.ZettaiActions
import com.self.fotf.exercises.chapter2.model.ListName
import com.self.fotf.exercises.chapter2.model.ToDoList
import com.self.fotf.exercises.chapter2.model.User
import com.self.fotf.exercises.chapter2.service.Zettai
import com.ubertob.pesticide.core.DdtProtocol
import com.ubertob.pesticide.core.DomainSetUp
import com.ubertob.pesticide.core.Http
import com.ubertob.pesticide.core.Ready
import org.http4k.client.JettyClient
import org.http4k.core.Method
import org.http4k.core.Request
import org.http4k.core.Response
import org.http4k.server.Jetty
import org.http4k.server.asServer

class HttpActions(env: String = "local") : ZettaiActions {

    override val protocol: DdtProtocol = Http(env)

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
        client( log (Request(
            method,
            "https://localhost:$zettaiPort/$path"
        )))

    override fun getToDoList(user: User, listName: ListName): ToDoList? {
        TODO("Not yet implemented")
    }
}