package com.self.fotf.exercises.chapter2

import org.http4k.core.HttpHandler
import org.http4k.core.Response
import org.http4k.core.Status

fun routes(
    c: HttpHandler,
    r: HttpHandler,
    u: HttpHandler,
    d: HttpHandler
): HttpHandler = { request ->
    when ("${request.method} ${request.uri.path}") {
        "POST /data"   -> c(request)
        "READ /data"   -> r(request)
        "UPDATE /data" -> u(request)
        "DELETE /data" -> d(request)
        else           -> Response(Status.NOT_FOUND)
    }
}