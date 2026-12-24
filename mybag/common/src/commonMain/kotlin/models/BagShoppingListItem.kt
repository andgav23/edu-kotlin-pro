package ru.otus.otuskotlin.mybag.common.models

data class BagShoppingListItem(
    var id: BagShoppingListItemId = BagShoppingListItemId.NONE,
    var name: String = "",
    var quantity: Int = 0,
    var purchased: Boolean = false,
)