package org.delcom.pam_p4_ifs23032.network.rumahadat.data

import com.google.gson.annotations.SerializedName

data class ResponseRumahAdatList(
    @SerializedName("data") val data: List<ResponseRumahAdat>?
)