package com.example.nammamela.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nammamela.data.model.CastMember
import com.example.nammamela.ui.components.GradientHeader
import com.example.nammamela.ui.theme.*
import com.example.nammamela.viewmodel.CastViewModel

/**
 * Edit Cast Screen — Manager Cast Management.
 * Allows managers to add, edit, or delete cast members.
 */
@Composable
fun EditCastScreen(
    castId: Int,
    playId: Int,
    onNavigateBack: () -> Unit,
    castViewModel: CastViewModel = viewModel()
) {
    val castState by castViewModel.getCastMemberById(castId).collectAsState(initial = null)
    val isOperationPending by castViewModel.isOperationPending.collectAsState()

    var actorName by remember { mutableStateOf("") }
    var roleName by remember { mutableStateOf("") }
    var imageUrl by remember { mutableStateOf("") }
    var isMainCharacter by remember { mutableStateOf(false) }

    // Initialize fields when cast data is loaded (if editing existing)
    LaunchedEffect(castState) {
        if (castId != 0) {
            castState?.let {
                actorName = it.actorName
                roleName = it.roleName
                imageUrl = it.imageUrl
                isMainCharacter = it.isMainCharacter
            }
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            // ── Header ──
            Box {
                GradientHeader(
                    title = if (castId == 0) "🎭 Add Performer" else "✍️ Edit Performer",
                    subtitle = "Manager Access — Cast Management"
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

            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Cast Details",
                    style = MaterialTheme.typography.titleLarge,
                    color = GoldLight,
                    fontWeight = FontWeight.Bold
                )

                // ── Input Fields ──
                EditTextField(value = actorName, onValueChange = { actorName = it }, label = "Actor Name")
                EditTextField(value = roleName, onValueChange = { roleName = it }, label = "Role Name")
                EditTextField(value = imageUrl, onValueChange = { imageUrl = it }, label = "Image URL / Path")

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 8.dp)
                ) {
                    Checkbox(
                        checked = isMainCharacter,
                        onCheckedChange = { isMainCharacter = it },
                        colors = CheckboxDefaults.colors(checkedColor = Gold, uncheckedColor = Outline)
                    )
                    Text(
                        text = "Main Character (Lead Cast)",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // ── Action Buttons ──
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = {
                            val member = CastMember(
                                id = if (castId == 0) 0 else castId,
                                playId = playId,
                                actorName = actorName,
                                roleName = roleName,
                                imageUrl = imageUrl,
                                isMainCharacter = isMainCharacter
                            )
                            if (castId == 0) {
                                castViewModel.addCastMember(member) { onNavigateBack() }
                            } else {
                                castViewModel.updateCastMember(member) { onNavigateBack() }
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = DeepOrange),
                        enabled = !isOperationPending && actorName.isNotBlank() && roleName.isNotBlank()
                    ) {
                        if (isOperationPending) {
                            CircularProgressIndicator(modifier = Modifier.size(24.dp), color = GoldLight, strokeWidth = 2.dp)
                        } else {
                            Icon(Icons.Default.Save, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Save Performer", fontWeight = FontWeight.Bold, color = GoldLight)
                        }
                    }

                    if (castId != 0) {
                        OutlinedButton(
                            onClick = {
                                castState?.let {
                                    castViewModel.deleteCastMember(it) { onNavigateBack() }
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(56.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = ErrorRed),
                            border = androidx.compose.foundation.BorderStroke(1.dp, ErrorRed),
                            enabled = !isOperationPending
                        ) {
                            Icon(Icons.Default.Delete, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Remove from Cast")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EditTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Gold,
            unfocusedBorderColor = OutlineVariant,
            focusedLabelColor = GoldLight,
            cursorColor = GoldLight
        )
    )
}
