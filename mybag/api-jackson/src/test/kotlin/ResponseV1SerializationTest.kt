import ru.otus.otuskotlin.mybag.api.v1.apiV1Mapper
import ru.otus.otuskotlin.mybag.api.v1.models.ResponseResult
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListCreateResponse
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListItem
import ru.otus.otuskotlin.mybag.api.v1.models.ShoppingListResponseObject
import java.util.UUID
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals

class ResponseV1SerializationTest {

    private val response = ShoppingListCreateResponse(
        result = ResponseResult.SUCCESS,
        shoppingList = ShoppingListResponseObject(
            id = UUID.fromString("11111111-1111-1111-1111-111111111111"),
            name = "Продукты",
            itemList = listOf(
                ShoppingListItem(
                    id = UUID.fromString("22222222-2222-2222-2222-222222222222"),
                    name = "Молоко",
                    quantity = 2,
                    purchased = false,
                ),
            ),
            active = true,
        ),
    )

    @Test
    fun serialize() {
        val json = apiV1Mapper.writeValueAsString(response)

        assertContains(json, Regex("\"result\":\\s*\"success\""))
        assertContains(json, Regex("\"name\":\\s*\"Продукты\""))
        assertContains(json, Regex("\"active\":\\s*true"))
    }

    @Test
    fun deserialize() {
        val json = apiV1Mapper.writeValueAsString(response)
        val obj = apiV1Mapper.readValue(json, ShoppingListCreateResponse::class.java)

        assertEquals(response, obj)
    }
}