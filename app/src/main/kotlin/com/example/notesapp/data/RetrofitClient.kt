package com.example.notesapp.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // Change this to your actual backend server address
    // For local development on Android Emulator: http://10.0.2.2:3000
    // For physical device: http://YOUR_COMPUTER_IP:3000
    private const val BASE_URL = "http://192.168.0.14:3000"

    val api: NotesApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NotesApi::class.java)
    }
}
