package ru.otus.otuskotlin.mybag.api.v1

import ru.otus.otuskotlin.mybag.api.v1.models.ItemCreate
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListCreateObject
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListCreateRequest
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListDebug
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListRequestDebugMode
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListRequestDebugStubs
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals

class RequestV1SerializationTest {

    private val request = ShoppingListCreateRequest(
        debug = ShoppingListDebug(
            mode = ShoppingListRequestDebugMode.STUB,
            stub = ShoppingListRequestDebugStubs.BAD_ITEMS,
        ),
        shoppingList = ShoppingListCreateObject(
            name = "Продукты",
            itemList = listOf(
                ItemCreate(name = "Молоко", quantity = 2),
            ),
        ),
    )

    @Test
    fun serialize() {

        val json = apiV1Mapper.writeValueAsString(request)

        assertContains(json, Regex("\"name\":\\s*\"Продукты\""))
        assertContains(json, Regex("\"mode\":\\s*\"stub\""))
        assertContains(json, Regex("\"stub\":\\s*\"badItems\""))
    }

    @Test
    fun deserialize() {

        val json = apiV1Mapper.writeValueAsString(request)

        val obj = apiV1Mapper.readValue(json, ShoppingListCreateRequest::class.java)

        assertEquals(request, obj)
    }
}