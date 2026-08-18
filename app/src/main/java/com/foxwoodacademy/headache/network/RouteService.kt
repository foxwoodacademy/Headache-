package com.foxwoodacademy.headache.network

import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

// Very small ORS route request/response stubs. Replace with real models as needed.

data class OrsRequest(val coordinates: List<List<Double>>)
data class OrsSummary(val distance: Double)

data class OrsResponse(val routes: List<OrsRoute>?)
data class OrsRoute(val summary: OrsSummary?)

interface RouteService {
    @Headers("Content-Type: application/json")
    @POST("v2/directions/driving-car/json")
    suspend fun getRoute(@Body req: OrsRequest): Response<OrsResponse>

    companion object {
        fun create(apiKey: String?): RouteService {
            val retrofit = Retrofit.Builder()
                .baseUrl("https://api.openrouteservice.org/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
            return retrofit.create(RouteService::class.java)
        }
    }
}
