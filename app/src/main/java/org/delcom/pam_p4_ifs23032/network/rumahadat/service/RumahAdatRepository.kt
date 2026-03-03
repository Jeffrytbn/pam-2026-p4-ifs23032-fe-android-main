package org.delcom.pam_p4_ifs23032.network.rumahadat.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23032.helper.SuspendHelper
import org.delcom.pam_p4_ifs23032.network.data.ResponseMessage
import org.delcom.pam_p4_ifs23032.network.rumahadat.data.ResponseRumahAdat
import org.delcom.pam_p4_ifs23032.network.rumahadat.data.ResponseRumahAdatAdd
import org.delcom.pam_p4_ifs23032.network.rumahadat.data.ResponseRumahAdatList

class RumahAdatRepository(private val api: RumahAdatApiService) : IRumahAdatRepository {
    override suspend fun getAll(search: String?): ResponseMessage<List<ResponseRumahAdat>?> {
        return SuspendHelper.safeApiCall { api.getAll(search) }
    }

    override suspend fun post(
        nama: RequestBody,
        asal: RequestBody,
        deskripsi: RequestBody,
        ciriKhas: RequestBody,
        fungsi: RequestBody,
        file: MultipartBody.Part
    ): ResponseMessage<ResponseRumahAdatAdd?> {
        return SuspendHelper.safeApiCall {
            api.post(
                nama = nama,
                asal = asal,
                deskripsi = deskripsi,
                ciriKhas = ciriKhas,
                fungsi = fungsi,
                file = file
            )
        }
    }

    override suspend fun getById(id: String): ResponseMessage<ResponseRumahAdat?> {
        return SuspendHelper.safeApiCall { api.getById(id) }
    }

    override suspend fun put(
        id: String,
        nama: RequestBody,
        asal: RequestBody,
        deskripsi: RequestBody,
        ciriKhas: RequestBody,
        fungsi: RequestBody,
        file: MultipartBody.Part?
    ): ResponseMessage<String?> {
        return SuspendHelper.safeApiCall {
            api.put(
                id = id,
                nama = nama,
                asal = asal,
                deskripsi = deskripsi,
                ciriKhas = ciriKhas,
                fungsi = fungsi,
                file = file
            )
        }
    }

    override suspend fun delete(id: String): ResponseMessage<String?> {
        return SuspendHelper.safeApiCall { api.delete(id) }
    }
}
