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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Publish
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.ArtistVaultTrack
import com.example.ui.components.VuMeterVisualizer
import com.example.ui.theme.BattleCyan
import com.example.ui.theme.BattleRed
import com.example.ui.theme.BorderHighlight
import com.example.ui.theme.CarbonPanel
import com.example.ui.theme.CashGold
import com.example.ui.theme.CashGoldAmber
import com.example.ui.theme.CashGoldBright
import com.example.ui.theme.CashGoldDark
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
fun ProfileScreen(
    viewModel: CashStageViewModel,
    modifier: Modifier = Modifier
) {
    val profile by viewModel.userProfile.collectAsStateWithLifecycle()
    val battles by viewModel.battles.collectAsStateWithLifecycle()
    val vuLevel by viewModel.audioEngine.liveVuLevel.collectAsStateWithLifecycle()
    val publishedTracks by viewModel.publishedTracks.collectAsStateWithLifecycle()
    val unpublishedTracks by viewModel.unpublishedTracks.collectAsStateWithLifecycle()

    var activeTab by remember { mutableIntStateOf(0) }
    var isNewTrackDialogOpen by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DarkObsidian),
        contentPadding = PaddingValues(bottom = 90.dp)
    ) {
        // Profile Header Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = GraphiteCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, CashGoldDark.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Avatar
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.radialGradient(
                                        listOf(CashGold, CharcoalSurface)
                                    )
                                )
                                .border(2.dp, CashGold, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = profile.avatar, fontSize = 36.sp)
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = profile.stageName,
                                    color = CashGold,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 18.sp
                                )
                                if (profile.isVerified) {
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(
                                        imageVector = Icons.Default.Verified,
                                        contentDescription = "Verified Artist",
                                        tint = StudioElectricGreen,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                            Text(
                                text = "${profile.handle} • ${profile.crewName}",
                                color = TextSecondary,
                                fontSize = 12.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Surface(
                                color = BattleRed.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = profile.bioTitle,
                                    color = BattleRed,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = profile.bio,
                        color = TextPrimary,
                        fontSize = 13.sp,
                        lineHeight = 18.sp
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Stats Bar
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(DarkObsidian)
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("WINS", color = TextMuted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            Text("${profile.battlesWon}", color = CashGoldBright, fontWeight = FontWeight.Black, fontSize = 14.sp)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("LOSSES", color = TextMuted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            Text("${profile.battlesLost}", color = TextSecondary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("WIN RATE", color = TextMuted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            Text("${profile.winRate}%", color = StudioElectricGreen, fontWeight = FontWeight.Black, fontSize = 14.sp)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("BALANCE", color = TextMuted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            Text("${profile.csbBalance} CSB", color = StudioElectricGreen, fontWeight = FontWeight.Black, fontSize = 14.sp)
                        }
                    }
                }
            }
        }

        // Profile Sub-Tabs
        item {
            TabRow(
                selectedTabIndex = activeTab,
                containerColor = CharcoalSurface,
                contentColor = CashGold,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[activeTab]),
                        color = CashGold
                    )
                }
            ) {
                val tabs = listOf("Library Vault", "Sound FX Pad", "Recent Battles", "Badges")
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = activeTab == index,
                        onClick = { activeTab = index },
                        text = {
                            Text(
                                text = title,
                                fontSize = 11.sp,
                                fontWeight = if (activeTab == index) FontWeight.Bold else FontWeight.Normal,
                                color = if (activeTab == index) CashGold else TextSecondary
                            )
                        }
                    )
                }
            }
        }

        when (activeTab) {
            0 -> {
                // ARTIST LIBRARY & VAULT (PUBLISHED / UNPUBLISHED FOLDERS)
                item {
                    ArtistVaultLibrarySection(
                        publishedTracks = publishedTracks,
                        unpublishedTracks = unpublishedTracks,
                        onTogglePublish = { viewModel.toggleTrackPublished(it) },
                        onDeleteTrack = { viewModel.deleteVaultTrack(it) },
                        onOpenNewTrackDialog = { isNewTrackDialogOpen = true },
                        onPlayPreview = { viewModel.audioEngine.togglePlayPause() }
                    )
                }
            }

            1 -> {
                // Sound FX Trigger Pad
                item {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "LIVE CIPHER SOUNDBOARD & SFX",
                            color = CashGold,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        val sfxList = listOf(
                            Triple("📢 AIRHORN", "AIRHORN", BattleRed),
                            Triple("💥 808 DROP", "808_BOOM", CashGold),
                            Triple("⏪ REWIND", "REWIND", BattleCyan),
                            Triple("👏 CROWD CHEER", "CHEERING", StudioElectricGreen),
                            Triple("🔫 GUNSHOT", "GUNSHOT", StudioPurple),
                            Triple("🔔 ROUND BELL", "BELL", CashGoldAmber)
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            sfxList.take(3).forEach { (title, key, color) ->
                                SfxPadButton(
                                    title = title,
                                    color = color,
                                    modifier = Modifier.weight(1f),
                                    onClick = { viewModel.audioEngine.playSoundEffect(key) }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            sfxList.drop(3).forEach { (title, key, color) ->
                                SfxPadButton(
                                    title = title,
                                    color = color,
                                    modifier = Modifier.weight(1f),
                                    onClick = { viewModel.audioEngine.playSoundEffect(key) }
                                )
                            }
                        }
                    }
                }
            }

            2 -> {
                // Recent Battles
                items(battles) { battle ->
                    HomeBattleCard(
                        battle = battle,
                        onEnterBattle = {
                            viewModel.selectBattle(battle)
                            viewModel.navigateTo(com.example.viewmodel.NavDestination.BATTLES)
                        }
                    )
                }
            }

            3 -> {
                // Badges
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            Triple("👑 Queen of the 808s", "Held #1 spot in southern trap battles for 12 consecutive weeks.", CashGold),
                            Triple("🛡️ Verified Human Spitter", "100% human vocal authenticity score across all released master drops.", StudioElectricGreen),
                            Triple("⚔️ 50 Battle Veteran", "Participated and judged in over 50 Cash Stage arena showdowns.", BattleRed),
                            Triple("💎 Diamond Vault Owner", "Transacted over 10,000 CSB in royalties and cipher prizes.", BattleCyan)
                        ).forEach { (title, desc, color) ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = GraphiteCard),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.dp, color.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(36.dp)
                                            .clip(CircleShape)
                                            .background(color.copy(alpha = 0.2f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(imageVector = Icons.Default.EmojiEvents, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(text = title, color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text(text = desc, color = TextSecondary, fontSize = 11.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (isNewTrackDialogOpen) {
        CreateVaultTrackDialog(
            onDismiss = { isNewTrackDialogOpen = false },
            onCreate = { title, genre, bpm, isPublished, notes ->
                viewModel.createNewVaultTrack(title, genre, bpm, isPublished, notes)
                isNewTrackDialogOpen = false
            }
        )
    }
}

@Composable
fun ArtistVaultLibrarySection(
    publishedTracks: List<ArtistVaultTrack>,
    unpublishedTracks: List<ArtistVaultTrack>,
    onTogglePublish: (ArtistVaultTrack) -> Unit,
    onDeleteTrack: (ArtistVaultTrack) -> Unit,
    onOpenNewTrackDialog: () -> Unit,
    onPlayPreview: () -> Unit
) {
    var activeFolder by remember { mutableStateOf("PUBLISHED") } // "PUBLISHED" vs "UNPUBLISHED"

    Column(modifier = Modifier.padding(16.dp)) {
        // Library Overview Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "ARTIST VAULT & LIBRARY",
                    color = CashGold,
                    fontWeight = FontWeight.Black,
                    fontSize = 14.sp
                )
                Text(
                    text = "Published catalog • Private unreleased stems & drafts",
                    color = TextSecondary,
                    fontSize = 11.sp
                )
            }

            Button(
                onClick = onOpenNewTrackDialog,
                colors = ButtonDefaults.buttonColors(containerColor = CashGold, contentColor = Color.Black),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = null, modifier = Modifier.size(15.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("NEW TRACK", fontWeight = FontWeight.Bold, fontSize = 11.sp)
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Folder Tabs (Published vs Unpublished)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Folder 1: Published
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { activeFolder = "PUBLISHED" }
                    .border(
                        1.5.dp,
                        if (activeFolder == "PUBLISHED") CashGold else BorderHighlight,
                        RoundedCornerShape(12.dp)
                    ),
                color = if (activeFolder == "PUBLISHED") CarbonPanel else CharcoalSurface
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (activeFolder == "PUBLISHED") Icons.Default.FolderOpen else Icons.Default.Folder,
                        contentDescription = null,
                        tint = CashGold,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "PUBLISHED",
                            color = if (activeFolder == "PUBLISHED") CashGoldBright else TextPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                        Text(
                            text = "${publishedTracks.size} Live Drops",
                            color = TextSecondary,
                            fontSize = 10.sp
                        )
                    }
                }
            }

            // Folder 2: Unpublished
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { activeFolder = "UNPUBLISHED" }
                    .border(
                        1.5.dp,
                        if (activeFolder == "UNPUBLISHED") StudioPurple else BorderHighlight,
                        RoundedCornerShape(12.dp)
                    ),
                color = if (activeFolder == "UNPUBLISHED") CarbonPanel else CharcoalSurface
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (activeFolder == "UNPUBLISHED") Icons.Default.FolderOpen else Icons.Default.Folder,
                        contentDescription = null,
                        tint = StudioPurple,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "UNPUBLISHED",
                            color = if (activeFolder == "UNPUBLISHED") StudioPurple else TextPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                        Text(
                            text = "${unpublishedTracks.size} Private Demos",
                            color = TextSecondary,
                            fontSize = 10.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Tracks List inside Active Folder
        val currentTracks = if (activeFolder == "PUBLISHED") publishedTracks else unpublishedTracks

        if (currentTracks.isEmpty()) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = CharcoalSurface,
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.FolderOpen,
                        contentDescription = null,
                        tint = TextMuted,
                        modifier = Modifier.size(36.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (activeFolder == "PUBLISHED") "No published tracks yet" else "No unpublished drafts in vault",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                }
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                currentTracks.forEach { track ->
                    VaultTrackCard(
                        track = track,
                        onTogglePublish = { onTogglePublish(track) },
                        onDelete = { onDeleteTrack(track) },
                        onPlay = onPlayPreview
                    )
                }
            }
        }
    }
}

@Composable
fun VaultTrackCard(
    track: ArtistVaultTrack,
    onTogglePublish: () -> Unit,
    onDelete: () -> Unit,
    onPlay: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = GraphiteCard),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (track.isPublished) CashGoldDark.copy(alpha = 0.4f) else StudioPurple.copy(alpha = 0.4f)
        )
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = track.title,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Text(
                        text = "${track.genre} • ${track.bpm} BPM • ${track.duration}",
                        color = TextSecondary,
                        fontSize = 11.sp
                    )
                }

                Surface(
                    color = if (track.isPublished) StudioElectricGreen.copy(alpha = 0.2f) else StudioPurple.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = if (track.isPublished) "PUBLISHED" else "UNPUBLISHED / VAULT",
                        color = if (track.isPublished) StudioElectricGreen else StudioPurple,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            if (track.notes.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "📝 ${track.notes}",
                    color = TextMuted,
                    fontSize = 11.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onPlay,
                    colors = ButtonDefaults.buttonColors(containerColor = CharcoalSurface, contentColor = CashGold),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(imageVector = Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(15.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("PREVIEW", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = onTogglePublish,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (track.isPublished) CharcoalSurface else CashGold,
                        contentColor = if (track.isPublished) TextPrimary else Color.Black
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1.3f)
                ) {
                    Icon(
                        imageVector = if (track.isPublished) Icons.Default.Lock else Icons.Default.Publish,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (track.isPublished) "UNPUBLISH" else "PUBLISH TO ARENA",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black
                    )
                }

                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = TextMuted, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
fun CreateVaultTrackDialog(
    onDismiss: () -> Unit,
    onCreate: (String, String, Int, Boolean, String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var genre by remember { mutableStateOf("Southern Trap / 808") }
    var bpm by remember { mutableIntStateOf(140) }
    var isPublished by remember { mutableStateOf(false) }
    var notes by remember { mutableStateOf("Recorded in Bama Studio with aggressive cadence.") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(text = "Add Track to Artist Library", color = CashGold, fontWeight = FontWeight.Bold, fontSize = 17.sp)
        },
        text = {
            Column(modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Track Title", color = TextSecondary) },
                    placeholder = { Text("e.g. Bama Queen Anthem") },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CashGold, focusedTextColor = TextPrimary),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = genre,
                    onValueChange = { genre = it },
                    label = { Text("Genre", color = TextSecondary) },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CashGold, focusedTextColor = TextPrimary),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Folder: ${if (isPublished) "PUBLISHED (Public Arena)" else "UNPUBLISHED (Private Vault)"}", color = CashGoldBright, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    androidx.compose.material3.Switch(
                        checked = isPublished,
                        onCheckedChange = { isPublished = it }
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Production Notes", color = TextSecondary) },
                    minLines = 2,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CashGold, focusedTextColor = TextPrimary),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        onCreate(title, genre, bpm, isPublished, notes)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = CashGold, contentColor = Color.Black)
            ) {
                Text("SAVE TO LIBRARY", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("CANCEL", color = TextSecondary)
            }
        },
        containerColor = GraphiteCard,
        shape = RoundedCornerShape(16.dp)
    )
}

@Composable
fun SfxPadButton(
    title: String,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .height(64.dp)
            .clip(RoundedCornerShape(12.dp))
            .border(1.dp, color.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
            .clickable { onClick() },
        color = CharcoalSurface,
        tonalElevation = 4.dp
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = title,
                color = color,
                fontWeight = FontWeight.Black,
                fontSize = 11.sp
            )
        }
    }
}
