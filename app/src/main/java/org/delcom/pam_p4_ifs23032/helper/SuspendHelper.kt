package org.delcom.pam_p4_ifs23032.helper

import android.util.Log
import com.google.gson.Gson
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.delcom.pam_p4_ifs23032.network.data.ResponseMessage
import retrofit2.HttpException
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost

object SuspendHelper {

    enum class SnackBarType(val title: String) {
        ERROR(title = "error"),
        SUCCESS(title = "success"),
        INFO(title = "info"),
        WARNING(title = "warning")
    }

    suspend fun showSnackBar(snackbarHost: SnackbarHostState, type: SnackBarType, message: String) {
        coroutineScope {
            launch {
                snackbarHost.showSnackbar(
                    message = "${type.title}|$message",
                    actionLabel = "Close",
                    duration = SnackbarDuration.Indefinite
                )
            }

            launch {
                delay(5_000)
                snackbarHost.currentSnackbarData?.dismiss()
            }
        }
    }

    suspend fun <T> safeApiCall(apiCall: suspend () -> ResponseMessage<T?>): ResponseMessage<T?> {
        return try {
            val response = apiCall()
            Log.d("API Response", response.toString())  // Debugging: log response from API
            response
        } catch (e: HttpException) {
            val errorResponse = e.response()?.errorBody()?.string()  // Capture error response
            Log.e("API Error", errorResponse ?: "Unknown error")  // Log the error response
            val jsonError = Gson().fromJson(errorResponse, ResponseMessage::class.java)  // Parse the error JSON

            ResponseMessage(
                status = "error",
                message = jsonError?.message ?: "Server error"
            )
        } catch (e: Exception) {
            e.printStackTrace()
            ResponseMessage(
                status = "error",
                message = e.message ?: "Unknown error"
            )
        }
    }
}