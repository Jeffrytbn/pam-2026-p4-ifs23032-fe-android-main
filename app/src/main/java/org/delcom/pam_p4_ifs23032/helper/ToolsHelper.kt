package org.delcom.pam_p4_ifs23032.helper

import android.content.Context
import android.net.Uri
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import org.delcom.pam_p4_ifs23032.BuildConfig
import java.io.File

object ToolsHelper {

    fun toAbsoluteUrl(path: String?): String? {
        if (path.isNullOrBlank()) return null
        val p = path.trim()
        return if (p.startsWith("http://") || p.startsWith("https://")) {
            p
        } else {
            BuildConfig.BASE_URL_PANTS_API.trimEnd('/') + "/" + p.trimStart('/')
        }
    }

    fun getPlantImageUrl(plantId: String): String {
        return "${BuildConfig.BASE_URL_PANTS_API}plants/${plantId}/image"
    }

    fun getRumahAdatImageUrl(id: String): String {
        return "${BuildConfig.BASE_URL_PANTS_API}rumahadat/${id}/image"
    }

    fun getProfilePhotoUrl(): String {
        return "${BuildConfig.BASE_URL_PANTS_API}profile/photo"
    }

    fun String.toRequestBodyText(): RequestBody {
        return this.toRequestBody("text/plain".toMediaTypeOrNull())
    }

    fun uriToMultipart(
        context: Context,
        uri: Uri,
        partName: String
    ): MultipartBody.Part {
        val file = uriToFile(context, uri)
        val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
        return MultipartBody.Part.createFormData(partName, file.name, requestFile)
    }

    fun uriToFile(context: Context, uri: Uri): File {
        val ext = when (context.contentResolver.getType(uri)) {
            "image/png" -> ".png"
            "image/jpeg", "image/jpg" -> ".jpg"
            "image/webp" -> ".webp"
            else -> ".jpg"
        }
        val file = File.createTempFile("upload", ext, context.cacheDir)
        context.contentResolver.openInputStream(uri)?.use { input ->
            file.outputStream().use { output -> input.copyTo(output) }
        }
        return file
    }
}