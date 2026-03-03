package org.delcom.pam_p4_ifs23032.network.rumahadat.data

import com.google.gson.annotations.SerializedName

data class ResponseRumahAdatAdd(
    @SerializedName("id") val id: String,
    @SerializedName("nama") val nama: String,
    @SerializedName("asal") val asal: String,
    @SerializedName("deskripsi") val deskripsi: String,
    @SerializedName("ciri_khas") val ciriKhas: String,
    @SerializedName("fungsi") val fungsi: String,
    @SerializedName("foto") val foto: String?
)