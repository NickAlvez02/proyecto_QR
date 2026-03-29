package com.techapp.api

import com.techapp.models.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // ── AUTH ────────────────────────────────────────────
    @POST("api/tecnico/login")
    @Headers("Accept: application/json")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @POST("api/tecnico/logout")
    suspend fun logout(@Header("Authorization") token: String): Response<ApiResponse>

    // ── ÓRDENES ─────────────────────────────────────────
    @GET("api/tecnico/ordenes")
    suspend fun getOrdenes(
        @Header("Authorization") token: String
    ): Response<OrdenesResponse>

    @GET("api/tecnico/ordenes/{id}")
    suspend fun getOrdenDetalle(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<OrdenDetalleResponse>

    @GET("api/tecnico/ordenes/qr/{serie}")
    suspend fun getOrdenPorQR(
        @Header("Authorization") token: String,
        @Path("serie") serie: String
    ): Response<OrdenDetalleResponse>

    // ── DIAGNÓSTICO ─────────────────────────────────────
    @POST("api/tecnico/diagnostico")
    suspend fun registrarDiagnostico(
        @Header("Authorization") token: String,
        @Body request: DiagnosticoRequest
    ): Response<ApiResponse>

    // ── REPARACIÓN ──────────────────────────────────────
    @POST("api/tecnico/reparacion")
    suspend fun registrarReparacion(
        @Header("Authorization") token: String,
        @Body request: ReparacionRequest
    ): Response<ApiResponse>

    // ── REFACCIONES ─────────────────────────────────────
    @GET("api/tecnico/refacciones")
    suspend fun getRefacciones(
        @Header("Authorization") token: String,
        @Query("buscar") buscar: String? = null
    ): Response<RefaccionesResponse>

    @POST("api/tecnico/refacciones/usar")
    suspend fun usarRefaccion(
        @Header("Authorization") token: String,
        @Body request: UsarRefaccionRequest
    ): Response<ApiResponse>

    // ── FINALIZAR ────────────────────────────────────────
    @POST("api/tecnico/finalizar")
    suspend fun finalizarServicio(
        @Header("Authorization") token: String,
        @Body request: FinalizarRequest
    ): Response<ApiResponse>
}
