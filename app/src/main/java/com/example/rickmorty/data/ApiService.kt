package com.example.rickmorty.data

import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    // Endpoint listujący wszystkie postacie (pierwsza strona).
    @GET("api/character")
    suspend fun getAllCharacters(): CharacterListResponse

    // Endpoint zwracający dane konkretnej postaci po ID.
    @GET("api/character/{id}")
    suspend fun getCharacter(@Path("id") id: Int): Character
}
