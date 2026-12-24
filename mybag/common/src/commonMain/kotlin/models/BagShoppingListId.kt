package ru.otus.otuskotlin.mybag.common.models

import kotlin.jvm.JvmInline

@JvmInline
value class BagShoppingListId(val id: String) {
    fun asString() = id

    companion object {
        val NONE = BagShoppingListId("")
    }
}