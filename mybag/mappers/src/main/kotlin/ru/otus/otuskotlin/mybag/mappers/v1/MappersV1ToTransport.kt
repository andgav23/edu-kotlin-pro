package ru.otus.otuskotlin.mybag.mappers.v1

import ru.otus.otuskotlin.mybag.api.v1.models.Error
import ru.otus.otuskotlin.mybag.api.v1.models.ResponseResult
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListCreateResponse
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListDeleteResponse
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListItem
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListReadResponse
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListResponseObject
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListSearchResponse
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListUpdateResponse
import ru.otus.otuskotlin.mybag.common.BagContext
import ru.otus.otuskotlin.mybag.common.models.BagCommand
import ru.otus.otuskotlin.mybag.common.models.BagError
import ru.otus.otuskotlin.mybag.common.models.BagShoppingList
import ru.otus.otuskotlin.mybag.common.models.BagShoppingListId
import ru.otus.otuskotlin.mybag.common.models.BagShoppingListItem
import ru.otus.otuskotlin.mybag.common.models.BagState
import java.util.UUID

// Единая точка выхода: по команде выбирает конкретный ответ.
fun BagContext.toTransport(): Any = when (command) {
    BagCommand.CREATE -> toTransportCreate()
    BagCommand.READ -> toTransportRead()
    BagCommand.UPDATE -> toTransportUpdate()
    BagCommand.DELETE -> toTransportDelete()
    BagCommand.SEARCH -> toTransportSearch()
    BagCommand.NONE -> throw IllegalStateException("Wrong command $command")
}

fun BagContext.toTransportCreate() = ShoppingListCreateResponse(
    result = state.toResult(),
    errors = errors.toTransportErrors(),
    shoppingList = shoppingListResponse.toTransport(),
)

fun BagContext.toTransportRead() = ShoppingListReadResponse(
    result = state.toResult(),
    errors = errors.toTransportErrors(),
    shoppingList = shoppingListResponse.toTransport(),
)

fun BagContext.toTransportUpdate() = ShoppingListUpdateResponse(
    result = state.toResult(),
    errors = errors.toTransportErrors(),
    shoppingList = shoppingListResponse.toTransport(),
)

fun BagContext.toTransportDelete() = ShoppingListDeleteResponse(
    result = state.toResult(),
    errors = errors.toTransportErrors(),
    shoppingList = shoppingListResponse.toTransport(),
)

fun BagContext.toTransportSearch() = ShoppingListSearchResponse(
    result = state.toResult(),
    errors = errors.toTransportErrors(),
    shoppingLists = shoppingListsResponse.toTransport(),
)

// ---------- внутренние модели → транспортные ----------

fun BagShoppingList.toTransport(): ShoppingListResponseObject = ShoppingListResponseObject(
    id = id.toTransport(),
    name = name,
    itemList = itemList.map { it.toTransport() },
    active = active,
)

private fun List<BagShoppingList>.toTransport(): List<ShoppingListResponseObject>? = this
    .map { it.toTransport() }
    .takeIf { it.isNotEmpty() }

private fun BagShoppingListItem.toTransport(): ShoppingListItem = ShoppingListItem(
    id = UUID.fromString(id.asString()),
    name = name,
    quantity = quantity,
    purchased = purchased,
)

internal fun BagShoppingListId.toTransport(): UUID = UUID.fromString(asString())

private fun List<BagError>.toTransportErrors(): List<Error>? = this
    .map { it.toTransport() }
    .takeIf { it.isNotEmpty() }

private fun BagError.toTransport() = Error(
    code = code.takeIf { it.isNotBlank() },
    group = group.takeIf { it.isNotBlank() },
    field = field.takeIf { it.isNotBlank() },
    message = message.takeIf { it.isNotBlank() },
)

private fun BagState.toResult(): ResponseResult? = when (this) {
    BagState.RUNNING -> ResponseResult.SUCCESS
    BagState.FINISHING -> ResponseResult.SUCCESS
    BagState.FAILING -> ResponseResult.ERROR
    BagState.NONE -> null
}