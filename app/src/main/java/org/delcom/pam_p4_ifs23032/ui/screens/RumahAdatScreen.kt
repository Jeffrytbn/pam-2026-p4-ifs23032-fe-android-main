package org.delcom.pam_p4_ifs23032.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.delcom.pam_p4_ifs23032.helper.ConstHelper
import org.delcom.pam_p4_ifs23032.helper.RouteHelper
import org.delcom.pam_p4_ifs23032.helper.ToolsHelper
import org.delcom.pam_p4_ifs23032.ui.components.BottomNavComponent
import org.delcom.pam_p4_ifs23032.ui.components.TopAppBarComponent
import org.delcom.pam_p4_ifs23032.ui.viewmodels.RumahAdatListUIState
import org.delcom.pam_p4_ifs23032.ui.viewmodels.RumahAdatViewModel

@Composable
fun RumahAdatScreen(
    navController: NavHostController,
    viewModel: RumahAdatViewModel
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBarComponent(navController = navController, title = "Rumah Adat", false)

        Box(modifier = Modifier.weight(1f)) {
            LaunchedEffect(Unit) { viewModel.getAll() }

            when (val state = uiState.list) {
                is RumahAdatListUIState.Loading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Memuat data...")
                    }
                }
                is RumahAdatListUIState.Error -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(state.message)
                    }
                }
                is RumahAdatListUIState.Success -> {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp)
                    ) {
                        items(state.data) { item ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(6.dp)
                                    .clickable {
                                        RouteHelper.to(
                                            navController,
                                            "rumah-adat/${item.id}"
                                        )
                                    },
                                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    AsyncImage(
                                        model = ToolsHelper.getRumahAdatImageUrl(item.id),
                                        contentDescription = item.nama,
                                        modifier = Modifier
                                            .size(64.dp)
                                            .clip(MaterialTheme.shapes.medium)
                                    )
                                    Spacer(Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(item.nama, style = MaterialTheme.typography.titleMedium)
                                        Text(item.asal, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }
                        item { Spacer(Modifier.height(72.dp)) }
                    }
                }
            }

            FloatingActionButton(
                onClick = { RouteHelper.to(navController, ConstHelper.RouteNames.RumahAdatAdd.path) },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Tambah")
            }
        }

        BottomNavComponent(navController = navController)
    }
}
