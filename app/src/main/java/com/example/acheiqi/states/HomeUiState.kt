package com.example.acheiqi.states

import androidx.annotation.DrawableRes
import com.example.acheiqi.R
import com.example.acheiqi.dtos.ItemResponse
import com.example.acheiqi.dtos.OptionResponse

data class HomeUiState(
    // variaveis para o estado da tela
    val success: Boolean = false,
    val error: String? = null,
    val loading: Boolean = false,

    // variaveis para "inputs"
    val selectedCategory: String? = null,
    val items: List<ItemResponse> = emptyList(),
    val categories: List<OptionResponse> = emptyList()
)

@DrawableRes
fun OptionResponse.getIcon(): Int {
    return when (this.label) {
        "Todos" -> R.drawable.outline_border_all_24
        "Documentos" -> R.drawable.outline_article_person_24
        "Materiais Escolares" -> R.drawable.sharp_book_ribbon_24
        "Eletrônicos" -> R.drawable.baseline_laptop_chromebook_24
        "Vestuário" -> R.drawable.outline_checkroom_24
        else -> R.drawable.baseline_inventory_24
    }
}
