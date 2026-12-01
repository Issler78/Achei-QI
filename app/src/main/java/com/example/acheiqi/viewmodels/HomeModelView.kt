package com.example.acheiqi.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.acheiqi.client.ApiService
import com.example.acheiqi.client.RetrofitClient
import com.example.acheiqi.dtos.CategoriesResponse
import com.example.acheiqi.dtos.ItemsResponse
import com.example.acheiqi.states.HomeUiState
import kotlinx.coroutines.launch
import retrofit2.Response

class HomeModelView(
    private val apiService: ApiService = RetrofitClient.apiService,
) : ViewModel() {
    var homeState by mutableStateOf(HomeUiState())
        private set // dessa forma, apenas ESTA classe pode mudar os valores de homeState, mesmo a variavel estando exposta a outros arquivos

    init {
        getCategories()
        getItems(category = null)
    }



    fun onChangeCategory(newValue: String){
        if(newValue == "Todos") {
            homeState = homeState.copy(selectedCategory = null)
            getItems(category = null)
        } else {
            homeState = homeState.copy(selectedCategory = newValue)
            getItems(category = homeState.selectedCategory)
        }
    }

    fun getItems(category: String?){
        viewModelScope.launch {
            homeState = homeState.copy(
                error = null,
                loading = true,
                selectedCategory = category
            )

            try {
                // chamando a api
                val response: Response<ItemsResponse> = apiService.getItems(category)

                // verificar se a response deu certo / se ela retornou 200 ou deu erro
                if (response.isSuccessful){
                    val items = response.body()?.items ?: emptyList()
                    homeState = homeState.copy(
                        loading = false,
                        success = true,
                        items = items
                    )

                } else {
                    val error = "Erro ao tentar buscar os objetos publicados."
                    homeState = homeState.copy(loading = false, error = error)
                }

            } catch (e: Exception) {
                homeState = homeState.copy(error = "Erro: ${e.message}", loading = false)
            }
        }
    }

    fun getCategories(){
        viewModelScope.launch {
            try {
                // chamando a api
                val response: Response<CategoriesResponse> = apiService.getCategories()

                // verificar se a response deu certo / se ela retornou 200 ou deu erro
                if (response.isSuccessful){
                    val categories = response.body()?.categories ?: emptyList()

                    homeState = homeState.copy(
                        categories = categories
                    )

                } else {
                    val error = "Erro ao tentar buscar as categorias."
                    homeState = homeState.copy(loading = false, error = error)
                }

            } catch (e: Exception) { }
        }
    }
}