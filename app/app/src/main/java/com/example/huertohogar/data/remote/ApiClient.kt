package com.example.huertohogar.data.remote

import com.example.huertohogar.data.remote.api.*
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Response
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Interceptor para agregar el Token JWT a las peticiones automáticamente.
 */
class AuthInterceptor(private val tokenProvider: () -> String?) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val token = tokenProvider()
        val req = if (token != null)
            chain.request()
                .newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        else chain.request()
        return chain.proceed(req)
    }
}

/**
 * Objeto Singleton [ApiClient] encargado de configurar y proveer la instancia de [Retrofit].
 * Documentación para presentación:
 * - Actúa como el puente entre el Frontend y el Backend.
 * - Convierte las clases de Kotlin a JSON y viceversa.
 */
object ApiClient {

    // URL BASE: Es la dirección "raíz" donde vive tu backend.
    // http://10.0.2.2:8080/ -> "localhost" para el emulador Android.
    private const val BASE_URL = "http://3.214.27.186:8080/"

    @Volatile
    var tokenProvider: () -> String? = { null }

    // Logger para ver qué datos viajan (útil para debug y mostrar en presentación)
    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    // Cliente HTTP (El "navegador" invisible de la app)
    private val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .addInterceptor(AuthInterceptor { tokenProvider() }) // Inyecta el token de seguridad
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    // Instancia de Retrofit (La librería que hace la magia)
    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create()) // Convierte JSON <-> Objetos
        .build()

    // Servicios API (Tus "enchufes" para cada funcionalidad)
    val authApi: AuthApiService by lazy { retrofit.create(AuthApiService::class.java) }
    val userApi: UserApiService by lazy { retrofit.create(UserApiService::class.java) }
    val productApi: ProductApiService by lazy { retrofit.create(ProductApiService::class.java) }
    val pedidoApi: PedidoApiService by lazy { retrofit.create(PedidoApiService::class.java) }
}
