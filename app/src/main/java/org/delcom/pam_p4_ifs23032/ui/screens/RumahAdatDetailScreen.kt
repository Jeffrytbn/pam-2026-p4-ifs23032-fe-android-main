package org.delcom.pam_p4_ifs23032.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.delcom.pam_p4_ifs23032.R
import org.delcom.pam_p4_ifs23032.helper.ConstHelper
import org.delcom.pam_p4_ifs23032.helper.RouteHelper
import org.delcom.pam_p4_ifs23032.helper.SuspendHelper
import org.delcom.pam_p4_ifs23032.helper.ToolsHelper
import org.delcom.pam_p4_ifs23032.ui.components.BottomNavComponent
import org.delcom.pam_p4_ifs23032.ui.components.TopAppBarComponent
import org.delcom.pam_p4_ifs23032.ui.viewmodels.RumahAdatActionUIState
import org.delcom.pam_p4_ifs23032.ui.viewmodels.RumahAdatUIState
import org.delcom.pam_p4_ifs23032.ui.viewmodels.RumahAdatViewModel

@Composable
fun RumahAdatDetailScreen(
    navController: NavHostController,
    snackbarHost: SnackbarHostState,
    viewModel: RumahAdatViewModel,
    id: String
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(id) { viewModel.getById(id) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBarComponent(navController = navController, title = "Detail Rumah Adat", true)

        Box(modifier = Modifier.weight(1f)) {
            when (val state = uiState.item) {
                is RumahAdatUIState.Loading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Memuat...")
                    }
                }

                is RumahAdatUIState.Error -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(state.message)
                    }
                }

                is RumahAdatUIState.Success -> {
                    val item = state.data

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        AsyncImage(
                            model = ToolsHelper.getRumahAdatImageUrl(item.id),
                            contentDescription = item.nama,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp),
                            contentScale = ContentScale.Crop,
                            placeholder = painterResource(R.drawable.img_placeholder),
                            error = painterResource(R.drawable.img_placeholder)
                        )

                        Spacer(Modifier.height(12.dp))
                        Text(item.nama, style = MaterialTheme.typography.headlineSmall)
                        Text(
                            item.asal,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(Modifier.height(12.dp))
                        Text("Deskripsi", style = MaterialTheme.typography.titleMedium)
                        Text(item.deskripsi)

                        Spacer(Modifier.height(12.dp))
                        Text("Ciri Khas", style = MaterialTheme.typography.titleMedium)
                        Text(item.ciriKhas)

                        Spacer(Modifier.height(12.dp))
                        Text("Fungsi", style = MaterialTheme.typography.titleMedium)
                        Text(item.fungsi)

                        Spacer(Modifier.height(20.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Button(onClick = { RouteHelper.to(navController, "rumah-adat/${item.id}/edit") }) {
                                Icon(Icons.Default.Edit, contentDescription = "Edit")
                                Spacer(Modifier.width(8.dp))
                                Text("Edit")
                            }

                            Button(
                                onClick = { viewModel.delete(item.id) },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                            ) {
                                Icon(Icons.Default.Delete, contentDescription = "Hapus")
                                Spacer(Modifier.width(8.dp))
                                Text("Hapus")
                            }
                        }
                    }
                }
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