package de.vaterott.api.korulite

fun interface Rule<T> {
    fun evaluate(fact: T): Boolean
}