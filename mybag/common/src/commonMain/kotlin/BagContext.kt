package ru.otus.otuskotlin.mybag.common

import ru.otus.otuskotlin.mybag.common.models.BagCommand
import ru.otus.otuskotlin.mybag.common.models.BagError
import ru.otus.otuskotlin.mybag.common.models.BagShoppingList
import ru.otus.otuskotlin.mybag.common.models.BagShoppingListFilter
import ru.otus.otuskotlin.mybag.common.models.BagState
import ru.otus.otuskotlin.mybag.common.models.BagStubs
import ru.otus.otuskotlin.mybag.common.models.BagWorkMode


data class BagContext(
    var command: BagCommand = BagCommand.NONE,
    var state: BagState = BagState.NONE,
    val errors: MutableList<BagError> = mutableListOf(),

    var workMode: BagWorkMode = BagWorkMode.PROD,
    var stubCase: BagStubs = BagStubs.NONE,

    var shoppingListRequest: BagShoppingList = BagShoppingList(),
    var filterRequest: BagShoppingListFilter = BagShoppingListFilter(),

    var shoppingListResponse: BagShoppingList = BagShoppingList(),
    var shoppingListsResponse: MutableList<BagShoppingList> = mutableListOf(),
)