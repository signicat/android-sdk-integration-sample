package eu.electronicid.integration_sample.sdk.utils

import eu.electronicid.sdk.discriminator.api.DiscriminatorApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import kotlin.coroutines.CoroutineContext

class TestRetrofit: CoroutineScope {
    override val coroutineContext: CoroutineContext
        get() = SupervisorJob()

    fun test(url: String) {
        val api = Retrofit.Builder()
            .baseUrl(url)
            .client(
                OkHttpClient()
                    .newBuilder()
                    .connectTimeout(30, TimeUnit.SECONDS)
                    .readTimeout(30, TimeUnit.SECONDS)
                    .addInterceptor(
                        HttpLoggingInterceptor().setLevel(
                            HttpLoggingInterceptor.Level.BODY
                        )
                    )
                    .build()
            )
            .addConverterFactory(GsonConverterFactory.create())
            .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
            .build()
            .create(DiscriminatorApi::class.java)
        launch {
            api.testDownload(0.1f)
        }
    }
}