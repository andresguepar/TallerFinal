package com.example.tallerfinal.ui

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.tallerfinal.MainActivity
import com.example.tallerfinal.model.Item
import com.example.tallerfinal.viewmodel.ItemsViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ItemListScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    private class FakeItemsViewModel : ItemsViewModel {
        private val _items = MutableStateFlow<List<Item>>(emptyList())
        override val items: Flow<List<Item>> = _items

        override fun addItem(title: String) {
            if (title.isNotBlank()) {
                _items.value = listOf(Item(title = title.trim())) + _items.value
            }
        }

        override fun deleteItem(item: Item) {
            _items.value = _items.value.filterNot { it.id == item.id }
        }
    }

    @Test
    fun whenInsertFromUi_itemShownInLazyColumn() {
        // Start with a clean fake vm
        val vm = FakeItemsViewModel()

        composeRule.setContent {
            com.example.tallerfinal.ui.theme.TallerFInalTheme {
                ItemListScreen(viewModel = vm)
            }
        }
        val inputText = "Elemento de prueba"
        composeRule.onNodeWithTag("input-field").performTextInput(inputText)
        composeRule.onNodeWithText("Agregar").performClick()

        // Verify list node exists and the item text appears
        composeRule.onNodeWithTag("lista").assertExists()
        composeRule.onNodeWithText(inputText).assertExists()
    }
}
