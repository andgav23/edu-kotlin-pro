package ru.otus.otuskotlin.mybag.api.v1

import com.fasterxml.jackson.annotation.JsonInclude
import ru.otus.otuskotlin.mybag.api.v1.models.IShoppingListAsyncRequest
import ru.otus.otuskotlin.mybag.api.v1.models.IShoppingListAsyncResponse
import tools.jackson.databind.DeserializationFeature
import tools.jackson.databind.MapperFeature
import tools.jackson.databind.json.JsonMapper
import tools.jackson.module.kotlin.kotlinModule

val apiV1Mapper: JsonMapper = JsonMapper.builder().run {
    addModule(kotlinModule())
    enable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
    enable(MapperFeature.USE_BASE_TYPE_AS_DEFAULT_IMPL)
    // Without it a null type field is written twice and replaces the real type
    changeDefaultPropertyInclusion { it.withValueInclusion(JsonInclude.Include.NON_NULL) }
    build()
}

//эти методы буду дальше использовать для асинхрона
@Suppress("unused")
fun apiV1RequestSerialize(request: IShoppingListAsyncRequest): String = apiV1Mapper.writeValueAsString(request)

//Несмотря на то что передаётся интерфейс IShoppingListAsyncRequest, Jackson читает конкретный подтип через дискриминатор,
// см. сгенерированное определение интерфейса
@Suppress("UNCHECKED_CAST", "unused")
fun <T : IShoppingListAsyncRequest> apiV1RequestDeserialize(json: String): T =
    apiV1Mapper.readValue(json, IShoppingListAsyncRequest::class.java) as T

@Suppress("unused")
fun apiV1ResponseSerialize(response: IShoppingListAsyncResponse): String = apiV1Mapper.writeValueAsString(response)

@Suppress("UNCHECKED_CAST", "unused")
fun <T : IShoppingListAsyncResponse> apiV1ResponseDeserialize(json: String): T =
    apiV1Mapper.readValue(json, IShoppingListAsyncResponse::class.java) as T
