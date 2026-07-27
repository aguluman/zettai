package com.self.fotf.exercises.chapter2.model

val pathElementPattern = Regex(pattern = "[A-Za-z0-9-]+")

data class User(
    val name: String
) {
    companion object {
        fun fromTrusted(name: String): User = User(name)
        fun fromUntrusted(name: String): User? =
            if (name.matches(pathElementPattern) && name.length in 1..40) fromTrusted(name) else null
    }
}
