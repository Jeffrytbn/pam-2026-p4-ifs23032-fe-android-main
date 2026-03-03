package org.delcom.pam_p4_ifs23032.network.rumahadat.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23032.network.data.ResponseMessage
import org.delcom.pam_p4_ifs23032.network.rumahadat.data.ResponseRumahAdat
import retrofit2.http.*

interface RumahAdatApiService {

    @GET("rumahadat")
    suspend fun getAll(
        @Query("search") search: String? = null
    ): ResponseMessage<List<ResponseRumahAdat>?>

    @Multipart
    @POST("rumahadat")
    suspend fun post(
        @Part("nama") nama: RequestBody,
        @Part("asal") asal: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("ciriKhas") ciriKhas: RequestBody,
        @Part("fungsi") fungsi: RequestBody,
        @Part file: MultipartBody.Part
    ): ResponseMessage<String?>

    @GET("rumahadat/{id}")
    suspend fun getById(
        @Path("id") id: String
    ): ResponseMessage<ResponseRumahAdat?>

    @GET("rumahadat/{id}/image")
    suspend fun getImage(
        @Path("id") id: String
    ): ResponseMessage<String?>

    @Multipart
    @PUT("rumahadat/{id}")
    suspend fun put(
        @Path("id") id: String,
        @Part("nama") nama: RequestBody,
        @Part("asal") asal: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("ciriKhas") ciriKhas: RequestBody,
        @Part("fungsi") fungsi: RequestBody,
        @Part file: MultipartBody.Part? = null
    ): ResponseMessage<String?>

    @DELETE("rumahadat/{id}")
    suspend fun delete(
        @Path("id") id: String
    ): ResponseMessage<String?>
}