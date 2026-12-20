package ru.otus.otuskotlin.mybag.common.models

data class BagError(
    val code: String = "",
    val group: String = "",
    val field: String = "",
    val message: String = "",
)