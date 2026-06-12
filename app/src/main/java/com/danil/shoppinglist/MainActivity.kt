package com.danil.shoppinglist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.danil.shoppinglist.ui.ShoppingListScreen
import com.danil.shoppinglist.ui.theme.ShoppingListTheme
import com.danil.shoppinglist.viewmodel.ShoppingViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: ShoppingViewModel = viewModel()
            val isDark = viewModel.isDarkTheme.collectAsStateWithLifecycle()
            ShoppingListTheme(darkTheme = isDark.value) {
                ShoppingListScreen(viewModel = viewModel)
            }
        }
    }
}