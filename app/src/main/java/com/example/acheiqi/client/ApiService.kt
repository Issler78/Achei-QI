package com.example.acheiqi.client

import com.example.acheiqi.dtos.CategoriesResponse
import com.example.acheiqi.dtos.CreateItemRequestDTO
import com.example.acheiqi.dtos.ItemsResponse
import com.example.acheiqi.dtos.LoginRequestDTO
import com.example.acheiqi.dtos.LoginResponse
import com.example.acheiqi.dtos.QiAffiliationsResponse
import com.example.acheiqi.dtos.QiUnitsResponse
import com.example.acheiqi.dtos.RegisterRequestDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

// rotas que serao chamadas
interface ApiService {
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequestDTO) : Response<Unit>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequestDTO) : Response<LoginResponse>

    @POST("items")
    suspend fun saveItem(@Body request: CreateItemRequestDTO) : Response<Unit>

    @GET("items")
    suspend fun getItems(@Query("category") category: String?): Response<ItemsResponse>

    @GET("metadata/categories")
    suspend fun getCategories(): Response<CategoriesResponse>

    @GET("metadata/qi-units")
    suspend fun getQiUnits(): Response<QiUnitsResponse>

    @GET("metadata/qi-affiliations")
    suspend fun getQiAffiliations(): Response<QiAffiliationsResponse>
}