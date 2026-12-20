package ru.otus.otuskotlin.mybag.mappers.v1

import ru.otus.otuskotlin.mybag.api.v1.models.ItemCreate
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListCreateObject
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListCreateRequest
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListDebug
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListDeleteObject
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListDeleteRequest
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListReadObject
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListReadRequest
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListRequestDebugMode
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListRequestDebugStubs
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListSearchFilter
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListSearchRequest
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListUpdateObject
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListUpdateRequest
import ru.otus.otuskotlin.mybag.common.BagContext
import ru.otus.otuskotlin.mybag.common.models.BagCommand
import ru.otus.otuskotlin.mybag.common.models.BagShoppingListItem
import ru.otus.otuskotlin.mybag.common.models.BagShoppingList
import ru.otus.otuskotlin.mybag.common.models.BagShoppingListFilter
import ru.otus.otuskotlin.mybag.common.models.BagShoppingListId
import ru.otus.otuskotlin.mybag.common.models.BagStubs
import ru.otus.otuskotlin.mybag.common.models.BagWorkMode
import ru.otus.otuskotlin.mybag.mappers.v1.exceptions.UnknownRequestClass
import java.util.UUID

// Единая точка входа: определяет конкретный тип запроса и зовёт нужную перегрузку.
fun BagContext.fromTransport(request: Any) = when (request) {
    is ShoppingListCreateRequest -> fromTransport(request)
    is ShoppingListReadRequest -> fromTransport(request)
    is ShoppingListUpdateRequest -> fromTransport(request)
    is ShoppingListDeleteRequest -> fromTransport(request)
    is ShoppingListSearchRequest -> fromTransport(request)
    else -> throw UnknownRequestClass(request.javaClass)
}

// ---------- вспомогательные конвертеры ----------

private fun UUID?.toBagListId(): BagShoppingListId =
    this?.toString()?.let { BagShoppingListId(it) } ?: BagShoppingListId.NONE

private fun ShoppingListDebug?.transportToWorkMode(): BagWorkMode = when (this?.mode) {
    ShoppingListRequestDebugMode.PROD -> BagWorkMode.PROD
    ShoppingListRequestDebugMode.TEST -> BagWorkMode.TEST
    ShoppingListRequestDebugMode.STUB -> BagWorkMode.STUB
    null -> BagWorkMode.PROD
}

private fun ShoppingListDebug?.transportToStubCase(): BagStubs = when (this?.stub) {
    ShoppingListRequestDebugStubs.SUCCESS -> BagStubs.SUCCESS
    ShoppingListRequestDebugStubs.BAD_ID -> BagStubs.BAD_ID
    ShoppingListRequestDebugStubs.BAD_NAME -> BagStubs.BAD_NAME
    ShoppingListRequestDebugStubs.BAD_ITEMS -> BagStubs.BAD_ITEMS
    ShoppingListRequestDebugStubs.CANNOT_DELETE -> BagStubs.CANNOT_DELETE
    null -> BagStubs.NONE
}

// ---------- CREATE ----------

fun BagContext.fromTransport(request: ShoppingListCreateRequest) {
    command = BagCommand.CREATE
    shoppingListRequest = request.shoppingList.toInternal()
    workMode = request.debug.transportToWorkMode()
    stubCase = request.debug.transportToStubCase()
}

private fun ShoppingListCreateObject?.toInternal(): BagShoppingList = if (this != null) {
    BagShoppingList(
        name = name,
        itemList = itemList?.map { it.toInternal() } ?: emptyList(),
    )
} else {
    BagShoppingList()
}

private fun ItemCreate.toInternal(): BagShoppingListItem = BagShoppingListItem(
    name = name,
    quantity = quantity,
    purchased = purchased ?: false,
)

// ---------- READ ----------

fun BagContext.fromTransport(request: ShoppingListReadRequest) {
    command = BagCommand.READ
    shoppingListRequest = request.shoppingList.toInternal()
    workMode = request.debug.transportToWorkMode()
    stubCase = request.debug.transportToStubCase()
}

private fun ShoppingListReadObject?.toInternal(): BagShoppingList = if (this != null) {
    BagShoppingList(id = id.toBagListId())
} else {
    BagShoppingList()
}

// ---------- UPDATE ----------

fun BagContext.fromTransport(request: ShoppingListUpdateRequest) {
    command = BagCommand.UPDATE
    shoppingListRequest = request.shoppingList.toInternal()
    workMode = request.debug.transportToWorkMode()
    stubCase = request.debug.transportToStubCase()
}

private fun ShoppingListUpdateObject?.toInternal(): BagShoppingList = if (this != null) {
    BagShoppingList(
        id = id.toBagListId(),
        name = name ?: "",
        itemList = itemList?.map { it.toInternal() } ?: emptyList(),
        active = active ?: true,
    )
} else {
    BagShoppingList()
}

// ---------- DELETE ----------

fun BagContext.fromTransport(request: ShoppingListDeleteRequest) {
    command = BagCommand.DELETE
    shoppingListRequest = request.shoppingList.toInternal()
    workMode = request.debug.transportToWorkMode()
    stubCase = request.debug.transportToStubCase()
}

private fun ShoppingListDeleteObject?.toInternal(): BagShoppingList = if (this != null) {
    BagShoppingList(id = id.toBagListId())
} else {
    BagShoppingList()
}

// ---------- SEARCH ----------

fun BagContext.fromTransport(request: ShoppingListSearchRequest) {
    command = BagCommand.SEARCH
    filterRequest = request.filter.toInternal()
    workMode = request.debug.transportToWorkMode()
    stubCase = request.debug.transportToStubCase()
}

private fun ShoppingListSearchFilter?.toInternal(): BagShoppingListFilter = BagShoppingListFilter(
    active = this?.active ?: true,
)