package com.bhavana.actionring.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import com.bhavana.actionring.model.ButtonData

class MainViewModel : ViewModel() {

    private val _isRingVisible = mutableStateOf(false)
    val isRingVisible: State<Boolean> = _isRingVisible

    private val _selectedButton = mutableStateOf<String?>(null)
    val selectedButton: State<String?> = _selectedButton

    val ringButtons = listOf(
        ButtonData("Add", Icons.Default.Add),
        ButtonData("Edit", Icons.Default.Edit),
        ButtonData("Delete", Icons.Default.Delete),
        ButtonData("Share", Icons.Default.Share),
        ButtonData("Call", Icons.Default.Call),
        ButtonData("Search", Icons.Default.Search),
        ButtonData("Settings", Icons.Default.Settings),
        ButtonData("Favorite", Icons.Default.Favorite)
    )

    fun toggleRingVisibility() {
        _isRingVisible.value = !_isRingVisible.value
    }

    fun onButtonClick(buttonName: String) {
        _selectedButton.value = buttonName
    }

    fun clearSelectedButton() {
        _selectedButton.value = null
    }
}