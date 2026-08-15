package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Percent
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.CollabProject
import com.example.ui.theme.BattleCyan
import com.example.ui.theme.BattleCyanDark
import com.example.ui.theme.BattleRed
import com.example.ui.theme.BorderHighlight
import com.example.ui.theme.CashGold
import com.example.ui.theme.CashGoldAmber
import com.example.ui.theme.CashGoldBright
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.DarkObsidian
import com.example.ui.theme.GraphiteCard
import com.example.ui.theme.StudioElectricGreen
import com.example.ui.theme.StudioPurple
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.CashStageViewModel

@Composable
fun CollabScreen(
    viewModel: CashStageViewModel,
    modifier: Modifier = Modifier
) {
    val collabs by viewModel.collabs.collectAsStateWithLifecycle()
    var selectedTab by remember { mutableStateOf("Open Collabs") }
    var isCreateCollabOpen by remember { mutableStateOf(false) }

    val filteredCollabs = when (selectedTab) {
        "Private Invitations" -> collabs.filter { it.isPrivate }
        "Ready to Drop" -> collabs.filter { it.status == "READY_TO_DROP" }
        else -> collabs.filter { !it.isPrivate }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DarkObsidian),
        contentPadding = PaddingValues(bottom = 90.dp)
    ) {
        // Header
        item {
            Surface(
                color = CharcoalSurface,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, BorderHighlight.copy(alpha = 0.4f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "COLLABORATION HUB",
                                color = CashGold,
                                fontWeight = FontWeight.Black,
                                fontSize = 18.sp,
                                letterSpacing = 0.5.sp
                            )
                            Text(
                                text = "Trade stems, negotiate royalty splits, team up on anthems",
                                color = TextSecondary,
                                fontSize = 11.sp
                            )
                        }

                        Button(
                            onClick = { isCreateCollabOpen = true },
                            colors = ButtonDefaults.buttonColors(containerColor = BattleCyan, contentColor = Color.Black),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.testTag("create_collab_button")
                        ) {
                            Icon(imageVector = Icons.Default.Add, contentDescription = "Create", modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("POST", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                    }
                }
            }
        }

        // Filter Tabs
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val tabs = listOf("Open Collabs", "Private Invitations", "Ready to Drop")
                items(tabs) { tab ->
                    FilterChip(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        label = { Text(tab, fontSize = 12.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BattleCyan,
                            selectedLabelColor = Color.Black,
                            containerColor = CharcoalSurface,
                            labelColor = TextSecondary
                        )
                    )
                }
            }
        }

        // Collabs List
        items(filteredCollabs) { collab ->
            CollabProjectCard(
                collab = collab,
                onJoinCollab = { viewModel.joinCollab(collab) }
            )
        }
    }

    // Create Collab Dialog
    if (isCreateCollabOpen) {
        CreateCollabDialog(
            onDismiss = { isCreateCollabOpen = false },
            onCreate = { title, genre, bpm, roles, splitA, splitB, splitC, isPriv, desc ->
                viewModel.createCollab(title, genre, bpm, roles, splitA, splitB, splitC, isPriv, desc)
                isCreateCollabOpen = false
            }
        )
    }
}

@Composable
fun CollabProjectCard(
    collab: CollabProject,
    onJoinCollab: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(16.dp))
            .border(1.dp, BattleCyan.copy(alpha = 0.35f), RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = GraphiteCard)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = collab.creatorAvatar, fontSize = 20.sp)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = collab.creatorName, color = CashGold, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }

                Surface(
                    color = if (collab.isPrivate) StudioPurple.copy(alpha = 0.2f) else BattleCyanDark.copy(alpha = 0.4f),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (collab.isPrivate) {
                            Icon(imageVector = Icons.Default.Lock, contentDescription = "Private", tint = StudioPurple, modifier = Modifier.size(12.dp))
                            Spacer(modifier = Modifier.width(2.dp))
                        }
                        Text(
                            text = if (collab.isPrivate) "PRIVATE CREW" else "${collab.genre.uppercase()} • ${collab.bpm} BPM",
                            color = if (collab.isPrivate) StudioPurple else BattleCyan,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = collab.title,
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
            Text(
                text = collab.description,
                color = TextSecondary,
                fontSize = 12.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Open Roles & Splits Pill
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(DarkObsidian)
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("OPEN ROLES", color = TextMuted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                    Text(collab.openRoles, color = CashGoldBright, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text("ROYALTY SPLITS", color = TextMuted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                    Text(
                        if (collab.splitC > 0) "${collab.splitA}% / ${collab.splitB}% / ${collab.splitC}%"
                        else "${collab.splitA}% / ${collab.splitB}%",
                        color = StudioElectricGreen,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Stems Progress
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Stems Contributed: ${collab.stemsUploaded}/${collab.totalStemsRequired}",
                    color = TextSecondary,
                    fontSize = 10.sp
                )
                Text(
                    text = "${collab.contributorsCount}/${collab.maxContributors} Artists",
                    color = BattleCyan,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            LinearProgressIndicator(
                progress = { collab.stemsUploaded.toFloat() / collab.totalStemsRequired },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp)),
                color = BattleCyan,
                trackColor = CharcoalSurface
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = onJoinCollab,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (collab.contributorsCount >= collab.maxContributors) CharcoalSurface else BattleCyan,
                    contentColor = if (collab.contributorsCount >= collab.maxContributors) TextMuted else Color.Black
                ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(36.dp)
            ) {
                Text(
                    text = if (collab.contributorsCount >= collab.maxContributors) "COLLAB FULL (IN PROGRESS)" else "JOIN COLLAB & CLAIM STEM (+50 CSB)",
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp
                )
            }
        }
    }
}

@Composable
fun CreateCollabDialog(
    onDismiss: () -> Unit,
    onCreate: (String, String, Int, String, Int, Int, Int, Boolean, String) -> Unit
) {
    var title by remember { mutableStateOf("Summer 808 Anthem") }
    var genre by remember { mutableStateOf("Trap") }
    var bpm by remember { mutableIntStateOf(136) }
    var roles by remember { mutableStateOf("Melodic Hook & 2nd Verse") }
    var splitA by remember { mutableIntStateOf(50) }
    var splitB by remember { mutableIntStateOf(50) }
    var isPrivate by remember { mutableStateOf(false) }
    var desc by remember { mutableStateOf("Looking for a lyricist with fast double-time flow to jump on track 2.") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("Create Collaboration Drop", color = BattleCyan, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Project Title", color = TextSecondary) },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BattleCyan, focusedTextColor = TextPrimary),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = genre,
                        onValueChange = { genre = it },
                        label = { Text("Genre", color = TextSecondary) },
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BattleCyan, focusedTextColor = TextPrimary),
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = bpm.toString(),
                        onValueChange = { bpm = it.toIntOrNull() ?: 130 },
                        label = { Text("BPM", color = TextSecondary) },
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BattleCyan, focusedTextColor = TextPrimary),
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = roles,
                    onValueChange = { roles = it },
                    label = { Text("Open Stem Roles Needed", color = TextSecondary) },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BattleCyan, focusedTextColor = TextPrimary),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text("Royalty Split: You ($splitA%) / Partner ($splitB%)", color = StudioElectricGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Slider(
                    value = splitA.toFloat(),
                    onValueChange = {
                        splitA = it.toInt()
                        splitB = 100 - splitA
                    },
                    valueRange = 20f..80f,
                    colors = SliderDefaults.colors(thumbColor = StudioElectricGreen, activeTrackColor = StudioElectricGreen)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Private Crew Invitation Only", color = TextPrimary, fontSize = 13.sp)
                    Switch(checked = isPrivate, onCheckedChange = { isPrivate = it })
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = desc,
                    onValueChange = { desc = it },
                    label = { Text("Description & Vibe", color = TextSecondary) },
                    minLines = 2,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BattleCyan, focusedTextColor = TextPrimary),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onCreate(title, genre, bpm, roles, splitA, splitB, 0, isPrivate, desc) },
                colors = ButtonDefaults.buttonColors(containerColor = BattleCyan, contentColor = Color.Black)
            ) {
                Text("POST COLLAB", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("CANCEL", color = TextSecondary)
            }
        },
        containerColor = CharcoalSurface,
        shape = RoundedCornerShape(16.dp)
    )
}
