package ru.otus.otuskotlin.mybag.mappers.v1

import ru.otus.otuskotlin.mybag.api.v1.models.ItemCreate
import ru.otus.otuskotlin.mybag.api.v1.models.ResponseResult
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListCreateObject
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListCreateRequest
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListCreateResponse
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListDebug
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListRequestDebugMode
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListRequestDebugStubs
import ru.otus.otuskotlin.mybag.common.BagContext
import ru.otus.otuskotlin.mybag.common.models.BagCommand
import ru.otus.otuskotlin.mybag.common.models.BagError
import ru.otus.otuskotlin.mybag.common.models.BagShoppingList
import ru.otus.otuskotlin.mybag.common.models.BagShoppingListItem
import ru.otus.otuskotlin.mybag.common.models.BagShoppingListItemId
import ru.otus.otuskotlin.mybag.common.models.BagShoppingListId
import ru.otus.otuskotlin.mybag.common.models.BagState
import ru.otus.otuskotlin.mybag.common.models.BagStubs
import ru.otus.otuskotlin.mybag.common.models.BagWorkMode
import kotlin.test.Test
import kotlin.test.assertEquals

class MapperTest {

    @Test
    fun fromTransport() {
        val req = ShoppingListCreateRequest(
            debug = ShoppingListDebug(
                mode = ShoppingListRequestDebugMode.STUB,
                stub = ShoppingListRequestDebugStubs.SUCCESS,
            ),
            shoppingList = ShoppingListCreateObject(
                name = "Продукты",
                itemList = listOf(ItemCreate(name = "Молоко", quantity = 2)),
            ),
        )

        val context = BagContext()
        context.fromTransport(req)

        assertEquals(BagCommand.CREATE, context.command)
        assertEquals(BagWorkMode.STUB, context.workMode)
        assertEquals(BagStubs.SUCCESS, context.stubCase)
        assertEquals(
            BagShoppingList(
                name = "Продукты",
                itemList = listOf(BagShoppingListItem(name = "Молоко", quantity = 2)),
            ),
            context.shoppingListRequest,
        )
    }

    @Test
    fun toTransport() {
        val context = BagContext(
            command = BagCommand.CREATE,
            state = BagState.RUNNING,
            shoppingListResponse = BagShoppingList(
                id = BagShoppingListId("11111111-1111-1111-1111-111111111111"),
                name = "Продукты",
                itemList = listOf(
                    BagShoppingListItem(
                        id = BagShoppingListItemId("22222222-2222-2222-2222-222222222222"),
                        name = "Молоко",
                        quantity = 2,
                    ),
                ),
                active = true,
            ),
            errors = mutableListOf(
                BagError(code = "err", group = "request", field = "name", message = "wrong name"),
            ),
        )

        val response = context.toTransport() as ShoppingListCreateResponse

        assertEquals(ResponseResult.SUCCESS, response.result)
        assertEquals("Продукты", response.shoppingList?.name)
        assertEquals(1, response.errors?.size)
        assertEquals("err", response.errors?.first()?.code)
    }
}