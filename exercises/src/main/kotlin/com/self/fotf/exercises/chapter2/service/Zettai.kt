package com.self.fotf.exercises.chapter2.service

import com.self.fotf.exercises.chapter2.interfaces.ZettaiHub
import com.self.fotf.exercises.chapter2.model.HtmlPage
import com.self.fotf.exercises.chapter2.model.ListName
import com.self.fotf.exercises.chapter2.model.ToDoItem
import com.self.fotf.exercises.chapter2.model.ToDoList
import com.self.fotf.exercises.chapter2.model.User
import org.http4k.core.HttpHandler
import org.http4k.core.Method
import org.http4k.core.Request
import org.http4k.core.Response
import org.http4k.core.Status
import org.http4k.core.body.form
import org.http4k.routing.bind
import org.http4k.routing.path
import org.http4k.routing.routes

data class Zettai(val hub: ZettaiHub) : HttpHandler {
    val routes = routes(
        "/todo/{user}/{list}" bind Method.GET to ::showList,//change the function to getToDoList
        "/todo/{user}/{list}" bind Method.GET to ::addNewItem
    )

    override fun invoke(req: Request): Response = routes(req)

    private fun addNewItem(request: Request): Response {
        val user = request.path("user")
            ?.let(::User)
            ?: return Response(Status.BAD_REQUEST)
        val listName = request.path("listname")
            ?.let(::ListName)
            ?: return Response(Status.BAD_REQUEST)
        val item = request.form("itemname")
            ?.let { ToDoItem(it) }
            ?: return Response(Status.BAD_REQUEST)

        return hub.addItemToList(user, listName, item)
            ?.let{ Response(Status.SEE_OTHER)
                .header("Location", "/todo/${user.name}/${listName.name}") }
            ?: Response(Status.NOT_FOUND)
    }

    private fun showList(request: Request): Response =
        request.let(::extractListData)
            .let(::fetchListContent)
            .let(::renderHtml)
            .let(::createResponse)


    fun extractListData(request: Request): Pair<User, ListName> {
        val user = request.path("user").orEmpty()
        val list = request.path("list").orEmpty()
        return User(user) to ListName(list)
    }

    fun fetchListContent(listId: Pair<User, ListName>): ToDoList =
        hub.getList(listId.first, listId.second)
            ?: error("List unknown")

    fun renderHtml(todoList: ToDoList): HtmlPage =
        HtmlPage(
            """
        <html>
            <body>
                <h1>Zettai</h1>
                <h2>${todoList.listName.name}</h2>
                <table>
                    <tbody>${renderItems(todoList.items)}</tbody>
            </body>
        </html>
    """.trimIndent()
        )

    fun renderItems(items: List<ToDoItem>): String =
        items.joinToString("") {
            """<tr><td>${it.description}</td></tr>"""
        }

    fun createResponse(html: HtmlPage): Response =
        Response.Companion(Status.OK).body(html.raw)

}