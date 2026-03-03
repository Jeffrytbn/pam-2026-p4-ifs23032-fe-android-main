package org.delcom.pam_p4_ifs23032.network.rumahadat.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23032.network.data.ResponseMessage
import org.delcom.pam_p4_ifs23032.network.rumahadat.data.ResponseRumahAdat
import org.delcom.pam_p4_ifs23032.network.rumahadat.data.ResponseRumahAdatAdd
import org.delcom.pam_p4_ifs23032.network.rumahadat.data.ResponseRumahAdatList

interface IRumahAdatRepository {
    suspend fun getAll(search: String? = null): ResponseMessage<List<ResponseRumahAdat>?>
    suspend fun post(
        nama: RequestBody,
        asal: RequestBody,
        deskripsi: RequestBody,
        ciriKhas: RequestBody,
        fungsi: RequestBody,
        file: MultipartBody.Part
    ): ResponseMessage<ResponseRumahAdatAdd?>
    suspend fun getById(id: String): ResponseMessage<ResponseRumahAdat?>
    suspend fun put(
        id: String,
        nama: RequestBody,
        asal: RequestBody,
        deskripsi: RequestBody,
        ciriKhas: RequestBody,
        fungsi: RequestBody,
        file: MultipartBody.Part? = null
    ): ResponseMessage<String?>
    suspend fun delete(id: String): ResponseMessage<String?>
}
