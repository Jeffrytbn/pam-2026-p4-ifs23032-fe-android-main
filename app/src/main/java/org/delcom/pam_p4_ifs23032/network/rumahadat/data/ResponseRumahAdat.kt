package org.delcom.pam_p4_ifs23032.network.rumahadat.data

import kotlinx.serialization.Serializable

@Serializable
data class ResponseRumahAdatData(
    val id: String,
    val nama: String,
    val asal: String,
    val deskripsi: String,
    val ciriKhas: String,
    val fungsi: String,
    val createdAt: String,
    val updatedAt: String
)