package com.example.acheiqi.states

import com.example.acheiqi.dtos.ItemResponse

data class HomeUiState(
    // variaveis para o estado da tela
    val success: Boolean = false,
    val error: String? = null,
    val loading: Boolean = false,

    // variaveis para "inputs"
    val selectedCategory: String? = null,
    val items: List<ItemResponse> = emptyList()
)