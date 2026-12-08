package com.example.rickmorty.data

import okhttp3.CertificatePinner
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object Network {

    private const val BASE_URL = "https://rickandmortyapi.com/"

    // ===== KROK 6: CERTIFICATE PINNING =====
    // ENABLE_PINNING = false  -> kroki 2-5 (po dodaniu user CA w NSC MITM działa)
    // ENABLE_PINNING = true   -> kroki 7-8 (pinning blokuje certyfikat mitmproxy)
    private const val ENABLE_PINNING = false

    // Podmień na SPKI uzyskany openssl-em ze strony rickandmortyapi.com
    // (patrz sprawozdanie, krok 6). Format: "sha256/<base64>".
    private const val PIN = "sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA="

    private fun buildClient(): OkHttpClient {
        val builder = OkHttpClient.Builder()
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BASIC
                }
            )
        if (ENABLE_PINNING) {
            builder.certificatePinner(
                CertificatePinner.Builder()
                    .add("rickandmortyapi.com", PIN)
                    .build()
            )
        }
        return builder.build()
    }

    val api: ApiService = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(buildClient())
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ApiService::class.java)
}
