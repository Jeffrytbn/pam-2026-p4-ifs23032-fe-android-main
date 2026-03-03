package org.delcom.pam_p4_ifs23032.network.rumahadat.data

import com.google.gson.annotations.SerializedName

data class ResponseRumahAdat(
    val id: String,
    val nama: String,
    val asal: String,
    val deskripsi: String,
    val ciriKhas: String,
    val fungsi: String,

    @SerializedName("pathGambar")
    val pathGambar: String? = null,  // <-- INI PENTING biar AsyncImage bisa pakai

    val createdAt: String? = null,
    val updatedAt: String? = null
)