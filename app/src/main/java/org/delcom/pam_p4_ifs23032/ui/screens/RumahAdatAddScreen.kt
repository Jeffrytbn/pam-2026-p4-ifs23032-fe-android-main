package org.delcom.pam_p4_ifs23032.ui.screens

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.delcom.pam_p4_ifs23032.helper.AlertHelper
import org.delcom.pam_p4_ifs23032.helper.AlertState
import org.delcom.pam_p4_ifs23032.helper.AlertType
import org.delcom.pam_p4_ifs23032.helper.ConstHelper
import org.delcom.pam_p4_ifs23032.helper.RouteHelper
import org.delcom.pam_p4_ifs23032.helper.SuspendHelper
import org.delcom.pam_p4_ifs23032.helper.ToolsHelper.toRequestBodyText
import org.delcom.pam_p4_ifs23032.helper.ToolsHelper.uriToMultipart
import org.delcom.pam_p4_ifs23032.ui.components.BottomNavComponent
import org.delcom.pam_p4_ifs23032.ui.components.TopAppBarComponent
import org.delcom.pam_p4_ifs23032.ui.viewmodels.RumahAdatActionUIState
import org.delcom.pam_p4_ifs23032.ui.viewmodels.RumahAdatViewModel

@Composable
fun RumahAdatAddScreen(
    navController: NavHostController,
    snackbarHost: SnackbarHostState,
    viewModel: RumahAdatViewModel
) {
    val uiState by viewModel.uiState.collectAsState()
    val alertState = remember { mutableStateOf(AlertState()) }

    var fileUri by remember { mutableStateOf<Uri?>(null) }
    var nama by remember { mutableStateOf("") }
    var asal by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }
    var ciriKhas by remember { mutableStateOf("") }
    var fungsi by remember { mutableStateOf("") }

    val context = LocalContext.current

    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        fileUri = uri
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBarComponent(navController = navController, title = "Tambah Rumah Adat", true)

        Box(modifier = Modifier.weight(1f)) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                if (alertState.value.isVisible) {
                    androidx.compose.material3.AlertDialog(
                        onDismissRequest = { AlertHelper.dismiss(alertState) },
                        title = { Text(alertState.value.type.title) },
                        text = { Text(alertState.value.message) },
                        confirmButton = {
                            androidx.compose.material3.TextButton(onClick = { AlertHelper.dismiss(alertState) }) {
                                Text("OK")
                            }
                        }
                    )
                }

                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        unfocusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        focusedBorderColor = MaterialTheme.colorScheme.primaryContainer,
                        cursorColor = MaterialTheme.colorScheme.primaryContainer,
                        unfocusedBorderColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    ),
                    label = { Text("Nama", color = MaterialTheme.colorScheme.onPrimaryContainer) },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )

                OutlinedTextField(
                    value = asal,
                    onValueChange = { asal = it },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        unfocusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        focusedBorderColor = MaterialTheme.colorScheme.primaryContainer,
                        cursorColor = MaterialTheme.colorScheme.primaryContainer,
                        unfocusedBorderColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    ),
                    label = { Text("Asal", color = MaterialTheme.colorScheme.onPrimaryContainer) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )

                OutlinedTextField(
                    value = deskripsi,
                    onValueChange = { deskripsi = it },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        unfocusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        focusedBorderColor = MaterialTheme.colorScheme.primaryContainer,
                        cursorColor = MaterialTheme.colorScheme.primaryContainer,
                        unfocusedBorderColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    ),
                    label = { Text("Deskripsi", color = MaterialTheme.colorScheme.onPrimaryContainer) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    minLines = 3
                )

                OutlinedTextField(
                    value = ciriKhas,
                    onValueChange = { ciriKhas = it },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        unfocusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        focusedBorderColor = MaterialTheme.colorScheme.primaryContainer,
                        cursorColor = MaterialTheme.colorScheme.primaryContainer,
                        unfocusedBorderColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    ),
                    label = { Text("Ciri Khas", color = MaterialTheme.colorScheme.onPrimaryContainer) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    minLines = 2
                )

                OutlinedTextField(
                    value = fungsi,
                    onValueChange = { fungsi = it },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        unfocusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        focusedBorderColor = MaterialTheme.colorScheme.primaryContainer,
                        cursorColor = MaterialTheme.colorScheme.primaryContainer,
                        unfocusedBorderColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    ),
                    label = { Text("Fungsi", color = MaterialTheme.colorScheme.onPrimaryContainer) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    minLines = 2
                )

                androidx.compose.material3.TextButton(
                    onClick = { picker.launch("image/*") },
                    modifier = Modifier.padding(top = 12.dp)
                ) {
                    Text(if (fileUri == null) "Pilih Gambar" else "Gambar dipilih")
                }
            }

            FloatingActionButton(
                onClick = {
                    if (fileUri == null) {
                        AlertHelper.show(alertState, AlertType.ERROR, "Gambar tidak boleh kosong!")
                        return@FloatingActionButton
                    }
                    if (nama.isBlank()) { AlertHelper.show(alertState, AlertType.ERROR, "Nama tidak boleh kosong!"); return@FloatingActionButton }
                    if (asal.isBlank()) { AlertHelper.show(alertState, AlertType.ERROR, "Asal tidak boleh kosong!"); return@FloatingActionButton }
                    if (deskripsi.isBlank()) { AlertHelper.show(alertState, AlertType.ERROR, "Deskripsi tidak boleh kosong!"); return@FloatingActionButton }
                    if (ciriKhas.isBlank()) { AlertHelper.show(alertState, AlertType.ERROR, "Ciri khas tidak boleh kosong!"); return@FloatingActionButton }
                    if (fungsi.isBlank()) { AlertHelper.show(alertState, AlertType.ERROR, "Fungsi tidak boleh kosong!"); return@FloatingActionButton }

                    onSave(
                        context,
                        viewModel,
                        nama,
                        asal,
                        deskripsi,
                        ciriKhas,
                        fungsi,
                        fileUri!!
                    )
                },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Save, contentDescription = "Simpan")
            }
        }

        BottomNavComponent(navController = navController)
    }

    LaunchedEffect(uiState.action) {
        when (val state = uiState.action) {
            is RumahAdatActionUIState.Success -> {
                SuspendHelper.showSnackBar(snackbarHost, SuspendHelper.SnackBarType.SUCCESS, state.message)
                RouteHelper.to(navController, ConstHelper.RouteNames.RumahAdat.path)
            }
            is RumahAdatActionUIState.Error -> {
                SuspendHelper.showSnackBar(snackbarHost, SuspendHelper.SnackBarType.ERROR, state.message)
            }
            else -> {}
        }
    }
}

private fun onSave(
    context: Context,
    viewModel: RumahAdatViewModel,
    nama: String,
    asal: String,
    deskripsi: String,
    ciriKhas: String,
    fungsi: String,
    file: Uri
) {
    val namaBody = nama.toRequestBodyText()
    val asalBody = asal.toRequestBodyText()
    val desBody = deskripsi.toRequestBodyText()
    val ciriBody = ciriKhas.toRequestBodyText()
    val fungsiBody = fungsi.toRequestBodyText()
    val filePart = uriToMultipart(context, file, "file")

    viewModel.post(
        nama = namaBody,
        asal = asalBody,
        deskripsi = desBody,
        ciriKhas = ciriBody,
        fungsi = fungsiBody,
        file = filePart
    )
}
