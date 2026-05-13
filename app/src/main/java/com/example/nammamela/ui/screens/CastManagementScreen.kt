package com.example.nammamela.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nammamela.ui.components.CastCard
import com.example.nammamela.ui.components.GradientHeader
import com.example.nammamela.ui.theme.*
import com.example.nammamela.viewmodel.CastViewModel

/**
 * Cast Management Screen — For Manager Access.
 * Allows adding, editing, and viewing all cast members in an editable list.
 */
@Composable
fun CastManagementScreen(
    onNavigateBack: () -> Unit,
    onNavigateToEditCast: (Int, Int) -> Unit,
    castViewModel: CastViewModel = viewModel()
) {
    val castMembers by castViewModel.castMembers.collectAsState()
    val isLoading by castViewModel.isLoading.collectAsState()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onNavigateToEditCast(0, 1) },
                containerColor = DeepOrange,
                contentColor = GoldLight
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Cast Member")
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Box {
                GradientHeader(
                    title = "⚙️ Manage Cast",
                    subtitle = "Manager Dashboard — Edit all performers"
                )
                IconButton(
                    onClick = onNavigateBack,
                    modifier = Modifier
                        .padding(top = 8.dp, start = 4.dp)
                        .align(Alignment.TopStart)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = GoldLight
                    )
                }
            }

            if (isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = GoldLight)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(castMembers) { member ->
                        Box(modifier = Modifier.fillMaxWidth()) {
                            CastCard(castMember = member)
                            IconButton(
                                onClick = { onNavigateToEditCast(member.id, member.playId) },
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = "Edit Member",
                                    tint = Gold.copy(alpha = 0.7f),
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(80.dp)) }
                }
            }
        }
    }
}
