package ru.otus.otuskotlin.mybag.common.models

data class BagShoppingList(
    var id: BagShoppingListId = BagShoppingListId.NONE,
    var name: String = "",
    var itemList: List<BagShoppingListItem> = emptyList(),
    var active: Boolean = true,
) {
    fun isEmpty() = this == NONE

    companion object {
        private val NONE = BagShoppingList()
    }
}