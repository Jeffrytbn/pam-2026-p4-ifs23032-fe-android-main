package org.delcom.pam_p4_ifs23032.ui.viewmodels

import androidx.annotation.Keep
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23032.network.rumahadat.data.ResponseRumahAdat
import org.delcom.pam_p4_ifs23032.network.rumahadat.service.IRumahAdatRepository
import javax.inject.Inject

sealed interface RumahAdatListUIState {
    data class Success(val data: List<ResponseRumahAdat>) : RumahAdatListUIState
    data class Error(val message: String) : RumahAdatListUIState
    object Loading : RumahAdatListUIState
}

sealed interface RumahAdatUIState {
    data class Success(val data: ResponseRumahAdat) : RumahAdatUIState
    data class Error(val message: String) : RumahAdatUIState
    object Loading : RumahAdatUIState
}

sealed interface RumahAdatActionUIState {
    data class Success(val message: String) : RumahAdatActionUIState
    data class Error(val message: String) : RumahAdatActionUIState
    object Loading : RumahAdatActionUIState
}

data class UIStateRumahAdat(
    val list: RumahAdatListUIState = RumahAdatListUIState.Loading,
    var item: RumahAdatUIState = RumahAdatUIState.Loading,
    var action: RumahAdatActionUIState = RumahAdatActionUIState.Loading
)

@HiltViewModel
@Keep
class RumahAdatViewModel @Inject constructor(
    private val repository: IRumahAdatRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(UIStateRumahAdat())
    val uiState = _uiState.asStateFlow()

    fun getAll(search: String? = null) {
        viewModelScope.launch {
            _uiState.update { it.copy(list = RumahAdatListUIState.Loading) }

            val res = runCatching { repository.getAll(search) }.getOrNull()
            _uiState.update {
                if (res == null) {
                    it.copy(list = RumahAdatListUIState.Error("Gagal terhubung ke server"))
                } else if (res.status == "success" && res.data != null) {
                    it.copy(list = RumahAdatListUIState.Success(res.data))
                } else {
                    it.copy(list = RumahAdatListUIState.Error(res.message))
                }
            }
        }
    }

    fun getById(id: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(item = RumahAdatUIState.Loading) }

            val res = runCatching { repository.getById(id) }.getOrNull()
            _uiState.update {
                if (res == null) {
                    it.copy(item = RumahAdatUIState.Error("Gagal terhubung ke server"))
                } else if (res.status == "success" && res.data != null) {
                    it.copy(item = RumahAdatUIState.Success(res.data))
                } else {
                    it.copy(item = RumahAdatUIState.Error(res.message))
                }
            }
        }
    }

    fun post(
        nama: RequestBody,
        asal: RequestBody,
        deskripsi: RequestBody,
        ciriKhas: RequestBody,
        fungsi: RequestBody,
        file: MultipartBody.Part
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(action = RumahAdatActionUIState.Loading) }

            val res = runCatching { repository.post(nama, asal, deskripsi, ciriKhas, fungsi, file) }.getOrNull()
            _uiState.update {
                if (res == null) {
                    it.copy(action = RumahAdatActionUIState.Error("Gagal terhubung ke server"))
                } else if (res.status == "success") {
                    it.copy(action = RumahAdatActionUIState.Success(res.message))
                } else {
                    it.copy(action = RumahAdatActionUIState.Error(res.message))
                }
            }
        }
    }

    fun put(
        id: String,
        nama: RequestBody,
        asal: RequestBody,
        deskripsi: RequestBody,
        ciriKhas: RequestBody,
        fungsi: RequestBody,
        file: MultipartBody.Part? = null
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(action = RumahAdatActionUIState.Loading) }

            val res = runCatching { repository.put(id, nama, asal, deskripsi, ciriKhas, fungsi, file) }.getOrNull()
            _uiState.update {
                if (res == null) {
                    it.copy(action = RumahAdatActionUIState.Error("Gagal terhubung ke server"))
                } else if (res.status == "success") {
                    it.copy(action = RumahAdatActionUIState.Success(res.message))
                } else {
                    it.copy(action = RumahAdatActionUIState.Error(res.message))
                }
            }
        }
    }

    fun delete(id: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(action = RumahAdatActionUIState.Loading) }

            val res = runCatching { repository.delete(id) }.getOrNull()
            _uiState.update {
                if (res == null) {
                    it.copy(action = RumahAdatActionUIState.Error("Gagal terhubung ke server"))
                } else if (res.status == "success") {
                    it.copy(action = RumahAdatActionUIState.Success(res.message))
                } else {
                    it.copy(action = RumahAdatActionUIState.Error(res.message))
                }
            }
        }
    }
}
