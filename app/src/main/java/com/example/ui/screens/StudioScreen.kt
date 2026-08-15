package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.FiberManualRecord
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Loop
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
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
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import com.example.audio.RhymeAssistant
import com.example.model.FxSettings
import com.example.model.StudioTrack
import com.example.ui.components.VuMeterVisualizer
import com.example.ui.components.WaveformVisualizer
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
import com.example.ui.theme.VuRed
import com.example.viewmodel.CashStageViewModel

@Composable
fun StudioScreen(
    viewModel: CashStageViewModel,
    modifier: Modifier = Modifier
) {
    val tracks by viewModel.studioTracks.collectAsStateWithLifecycle()
    val isPlaying by viewModel.audioEngine.isPlaying.collectAsStateWithLifecycle()
    val isRecording by viewModel.audioEngine.isRecording.collectAsStateWithLifecycle()
    val playProgress by viewModel.audioEngine.playbackProgress.collectAsStateWithLifecycle()
    val playSeconds by viewModel.audioEngine.currentPlayTimeSeconds.collectAsStateWithLifecycle()
    val vuLevel by viewModel.audioEngine.liveVuLevel.collectAsStateWithLifecycle()
    val bpm by viewModel.bpm.collectAsStateWithLifecycle()
    val isMetronomeOn by viewModel.isMetronomeOn.collectAsStateWithLifecycle()
    val masterVol by viewModel.masterVolume.collectAsStateWithLifecycle()
    val fxSettings by viewModel.fxSettings.collectAsStateWithLifecycle()
    val lyricsText by viewModel.lyricsPadText.collectAsStateWithLifecycle()
    val rhymeSuggestions by viewModel.rhymeSuggestions.collectAsStateWithLifecycle()
    val isRecordingBoothOpen by viewModel.isRecordingBoothOpen.collectAsStateWithLifecycle()
    val exportMessage by viewModel.isExportSuccess.collectAsStateWithLifecycle()

    var activeTab by remember { mutableIntStateOf(0) } // 0: Multitrack, 1: FX Rack, 2: Lyric Pad, 3: Master/Export
    var showAddTrackMenu by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DarkObsidian)
    ) {
        // DAW Master Header & Transport Bar
        Surface(
            color = CharcoalSurface,
            tonalElevation = 6.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, BorderHighlight.copy(alpha = 0.4f))
        ) {
            Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                // Top Transport Control Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Timecode display
                    Surface(
                        color = DarkObsidian,
                        shape = RoundedCornerShape(6.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, CashGold.copy(alpha = 0.5f))
                    ) {
                        val mins = playSeconds / 60
                        val secs = playSeconds % 60
                        Text(
                            text = String.format("%02d:%02d / 03:00", mins, secs),
                            color = CashGoldBright,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }

                    // Transport Buttons
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        // Metronome Toggle
                        IconButton(
                            onClick = { viewModel.toggleMetronome() },
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(if (isMetronomeOn) CashGold else GraphiteCard)
                        ) {
                            Text(
                                text = "⏰",
                                fontSize = 14.sp
                            )
                        }

                        // Stop
                        IconButton(
                            onClick = { viewModel.audioEngine.stop() },
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(GraphiteCard)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Stop,
                                contentDescription = "Stop",
                                tint = TextPrimary,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        // Play/Pause
                        IconButton(
                            onClick = { viewModel.audioEngine.togglePlayPause() },
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(CashGold)
                                .testTag("daw_play_pause_button")
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                contentDescription = "Play",
                                tint = Color.Black,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        // Record Booth Button
                        IconButton(
                            onClick = { viewModel.setRecordingBoothOpen(true) },
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(if (isRecording) VuRed else BattleRed)
                                .testTag("daw_record_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.FiberManualRecord,
                                contentDescription = "Record",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    // Master VU & BPM Pill
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        VuMeterVisualizer(level = vuLevel)
                        Spacer(modifier = Modifier.width(6.dp))
                        Surface(
                            color = DarkObsidian,
                            shape = RoundedCornerShape(6.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, BattleCyan.copy(alpha = 0.5f))
                        ) {
                            Text(
                                text = "$bpm BPM",
                                color = BattleCyan,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }

        // Studio Navigation Tabs (Multitrack, FX Rack, Lyric Pad, Export)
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
            val tabs = listOf("Multitrack (${tracks.size})", "FX Rack", "Lyric Pad", "Export & Master")
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = activeTab == index,
                    onClick = { activeTab = index },
                    text = {
                        Text(
                            text = title,
                            fontSize = 11.sp,
                            fontWeight = if (activeTab == index) FontWeight.Bold else FontWeight.Normal,
                            color = if (activeTab == index) CashGold else TextSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                )
            }
        }

        // Tab Content
        when (activeTab) {
            0 -> MultitrackDawTimelineView(
                tracks = tracks,
                playProgress = playProgress,
                onMuteToggle = { viewModel.toggleTrackMute(it) },
                onSoloToggle = { viewModel.toggleTrackSolo(it) },
                onVolumeChange = { track, vol -> viewModel.updateTrackVolume(track, vol) },
                onDuplicate = { viewModel.duplicateTrack(it) },
                onDelete = { viewModel.deleteTrack(it.id) },
                onAddTrackClick = { showAddTrackMenu = true }
            )
            1 -> StudioFxRackView(
                fx = fxSettings,
                onUpdateFx = { viewModel.updateFxSettings(it) },
                onApplyPreset = { viewModel.applyFxPreset(it) }
            )
            2 -> StudioLyricPadView(
                lyrics = lyricsText,
                rhymes = rhymeSuggestions,
                onLyricsChange = { viewModel.updateLyrics(it) },
                onSelectRhyme = { viewModel.insertRhymeIntoLyrics(it) },
                onAddPunchline = { viewModel.addRandomPunchline() }
            )
            3 -> StudioMasterExportView(
                tracksCount = tracks.size,
                bpm = bpm,
                onBpmChange = { viewModel.updateBpm(it) },
                masterVol = masterVol,
                onMasterVolChange = { viewModel.setMasterVolume(it) },
                onExportClick = { viewModel.exportStudioProject() }
            )
        }
    }

    // Add Track Selection Dialog
    if (showAddTrackMenu) {
        AlertDialog(
            onDismissRequest = { showAddTrackMenu = false },
            title = {
                Text("Add Studio Track (Up to 30)", color = CashGold, fontWeight = FontWeight.Bold)
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(
                        "MAIN_VOCAL" to "🎤 Lead Vocal Track",
                        "AD_LIB" to "🗣️ Ad-Lib & Chants Track",
                        "BACKING_VOCAL" to "👥 Backing Harmony Track",
                        "BEAT" to "🥁 Beat / 808 Instrumental Track",
                        "FX" to "⚡ FX & Sound Stems Track"
                    ).forEach { (type, label) ->
                        Button(
                            onClick = {
                                viewModel.addTrack(type)
                                showAddTrackMenu = false
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = GraphiteCard, contentColor = TextPrimary),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(label, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { showAddTrackMenu = false }) {
                    Text("CANCEL", color = TextSecondary)
                }
            },
            containerColor = CharcoalSurface,
            shape = RoundedCornerShape(16.dp)
        )
    }

    // Recording Booth Modal
    if (isRecordingBoothOpen) {
        RecordingBoothDialog(
            tracks = tracks,
            isRecording = isRecording,
            vuLevel = vuLevel,
            liveWaveform = viewModel.audioEngine.liveMicWaveform.collectAsStateWithLifecycle().value,
            onStartRecord = { viewModel.audioEngine.startRecording() },
            onSaveTake = { trackId -> viewModel.saveRecordedTake(trackId) },
            onDismiss = {
                viewModel.audioEngine.stop()
                viewModel.setRecordingBoothOpen(false)
            }
        )
    }

    // Export Success Dialog
    exportMessage?.let { msg ->
        AlertDialog(
            onDismissRequest = { viewModel.clearExportMessage() },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "🔥 ", fontSize = 20.sp)
                    Text("Master Render Complete", color = CashGold, fontWeight = FontWeight.Bold)
                }
            },
            text = {
                Text(msg, color = TextPrimary, fontSize = 13.sp)
            },
            confirmButton = {
                Button(
                    onClick = { viewModel.clearExportMessage() },
                    colors = ButtonDefaults.buttonColors(containerColor = CashGold, contentColor = Color.Black)
                ) {
                    Text("DONE", fontWeight = FontWeight.Bold)
                }
            },
            containerColor = GraphiteCard,
            shape = RoundedCornerShape(16.dp)
        )
    }
}

@Composable
fun MultitrackDawTimelineView(
    tracks: List<StudioTrack>,
    playProgress: Float,
    onMuteToggle: (StudioTrack) -> Unit,
    onSoloToggle: (StudioTrack) -> Unit,
    onVolumeChange: (StudioTrack, Float) -> Unit,
    onDuplicate: (StudioTrack) -> Unit,
    onDelete: (StudioTrack) -> Unit,
    onAddTrackClick: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp, vertical = 6.dp),
        contentPadding = PaddingValues(bottom = 90.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "STUDIO TIMELINE (${tracks.size}/30 TRACKS)",
                    color = CashGold,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )

                Button(
                    onClick = onAddTrackClick,
                    colors = ButtonDefaults.buttonColors(containerColor = CashGold, contentColor = Color.Black),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    modifier = Modifier.height(32.dp).testTag("add_track_button")
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Add Track", modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("ADD TRACK", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }
        }

        items(tracks) { track ->
            val waveList = track.waveformData.split(",").mapNotNull { it.trim().toIntOrNull() }
            val trackColor = when (track.type) {
                "BEAT" -> CashGold
                "MAIN_VOCAL" -> BattleRed
                "AD_LIB" -> BattleCyan
                "BACKING_VOCAL" -> StudioPurple
                else -> StudioElectricGreen
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, trackColor.copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = GraphiteCard)
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    // Track Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(trackColor)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = track.name,
                                color = TextPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }

                        // Track Quick Actions (Mute, Solo, Duplicate, Delete)
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            // Mute
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = if (track.isMuted) BattleRed else CarbonPanel,
                                modifier = Modifier
                                    .clickable { onMuteToggle(track) }
                                    .padding(2.dp)
                            ) {
                                Text(
                                    text = "M",
                                    color = if (track.isMuted) Color.White else TextSecondary,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }

                            // Solo
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = if (track.isSolo) CashGold else CarbonPanel,
                                modifier = Modifier
                                    .clickable { onSoloToggle(track) }
                                    .padding(2.dp)
                            ) {
                                Text(
                                    text = "S",
                                    color = if (track.isSolo) Color.Black else TextSecondary,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }

                            // Duplicate
                            IconButton(onClick = { onDuplicate(track) }, modifier = Modifier.size(24.dp)) {
                                Icon(imageVector = Icons.Default.ContentCopy, contentDescription = "Duplicate", tint = TextMuted, modifier = Modifier.size(14.dp))
                            }

                            // Delete
                            IconButton(onClick = { onDelete(track) }, modifier = Modifier.size(24.dp)) {
                                Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = TextMuted, modifier = Modifier.size(14.dp))
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Waveform Timeline Track
                    WaveformVisualizer(
                        waveformData = if (waveList.isNotEmpty()) waveList else List(20) { 40 },
                        playbackProgress = if (track.isMuted) 0f else playProgress,
                        barColorActive = trackColor,
                        barColorInactive = trackColor.copy(alpha = 0.25f),
                        modifier = Modifier.fillMaxWidth().height(42.dp)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    // Track Fader
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.VolumeUp, contentDescription = "Vol", tint = TextMuted, modifier = Modifier.size(16.dp))
                        Slider(
                            value = track.volume,
                            onValueChange = { onVolumeChange(track, it) },
                            valueRange = 0f..1f,
                            colors = SliderDefaults.colors(thumbColor = trackColor, activeTrackColor = trackColor),
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "${(track.volume * 100).toInt()}%",
                            color = TextSecondary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.width(36.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StudioFxRackView(
    fx: FxSettings,
    onUpdateFx: ((FxSettings) -> FxSettings) -> Unit,
    onApplyPreset: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentPadding = PaddingValues(bottom = 90.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Presets Selector
        item {
            Text(text = "VOCAL & MASTER FX PRESETS", color = CashGold, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(6.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val presets = listOf("Trap Heat", "Clean Polish", "Underground Grit", "T-Pain Snap")
                items(presets) { preset ->
                    FilterChip(
                        selected = fx.activePreset == preset,
                        onClick = { onApplyPreset(preset) },
                        label = { Text(preset, fontSize = 12.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = CashGold,
                            selectedLabelColor = Color.Black,
                            containerColor = GraphiteCard,
                            labelColor = TextPrimary
                        )
                    )
                }
            }
        }

        // Hard Tune / Auto-Tune Panel
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = GraphiteCard),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().border(1.dp, BattleCyan.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🎤 HARD TUNE / AUTO-TUNE", color = BattleCyan, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Switch(
                            checked = fx.hardTuneEnabled,
                            onCheckedChange = { enabled -> onUpdateFx { it.copy(hardTuneEnabled = enabled) } },
                            colors = SwitchDefaults.colors(checkedThumbColor = BattleCyan)
                        )
                    }

                    if (fx.hardTuneEnabled) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Key: ${fx.hardTuneKey}", color = TextPrimary, fontSize = 12.sp)
                            Text("Retune Speed: ${(fx.hardTuneSpeed * 100).toInt()}% (Hard Snap)", color = CashGold, fontSize = 12.sp)
                        }
                        Slider(
                            value = fx.hardTuneSpeed,
                            onValueChange = { speed -> onUpdateFx { it.copy(hardTuneSpeed = speed) } },
                            colors = SliderDefaults.colors(thumbColor = BattleCyan, activeTrackColor = BattleCyan)
                        )
                    }
                }
            }
        }

        // 3-Band Equalizer
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = GraphiteCard),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("🎚️ 3-BAND PARAMETRIC EQUALIZER", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Low / 808 Bass", color = TextSecondary, fontSize = 12.sp)
                        Text("${(fx.eqBass * 100).toInt()}%", color = CashGold, fontSize = 12.sp)
                    }
                    Slider(value = fx.eqBass, onValueChange = { b -> onUpdateFx { it.copy(eqBass = b) } }, colors = SliderDefaults.colors(thumbColor = CashGold, activeTrackColor = CashGold))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Mid Clarity", color = TextSecondary, fontSize = 12.sp)
                        Text("${(fx.eqMid * 100).toInt()}%", color = BattleCyan, fontSize = 12.sp)
                    }
                    Slider(value = fx.eqMid, onValueChange = { m -> onUpdateFx { it.copy(eqMid = m) } }, colors = SliderDefaults.colors(thumbColor = BattleCyan, activeTrackColor = BattleCyan))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("High Air / Presence", color = TextSecondary, fontSize = 12.sp)
                        Text("${(fx.eqTreble * 100).toInt()}%", color = StudioPurple, fontSize = 12.sp)
                    }
                    Slider(value = fx.eqTreble, onValueChange = { t -> onUpdateFx { it.copy(eqTreble = t) } }, colors = SliderDefaults.colors(thumbColor = StudioPurple, activeTrackColor = StudioPurple))
                }
            }
        }

        // Space & Dynamics (Reverb & Compressor)
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = GraphiteCard),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("✨ SPATIAL REVERB & DELAY", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Reverb Wet Mix", color = TextSecondary, fontSize = 12.sp)
                        Text("${(fx.reverbMix * 100).toInt()}%", color = CashGold, fontSize = 12.sp)
                    }
                    Slider(value = fx.reverbMix, onValueChange = { r -> onUpdateFx { it.copy(reverbMix = r) } }, colors = SliderDefaults.colors(thumbColor = CashGold, activeTrackColor = CashGold))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Echo Delay Time", color = TextSecondary, fontSize = 12.sp)
                        Text("${(fx.delayTime * 100).toInt()} ms", color = BattleCyan, fontSize = 12.sp)
                    }
                    Slider(value = fx.delayTime, onValueChange = { d -> onUpdateFx { it.copy(delayTime = d) } }, colors = SliderDefaults.colors(thumbColor = BattleCyan, activeTrackColor = BattleCyan))
                }
            }
        }
    }
}

@Composable
fun StudioLyricPadView(
    lyrics: String,
    rhymes: List<String>,
    onLyricsChange: (String) -> Unit,
    onSelectRhyme: (String) -> Unit,
    onAddPunchline: () -> Unit
) {
    val syllables = remember(lyrics) { RhymeAssistant.countSyllables(lyrics) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("📝 LYRIC PAD & RHYME ASSISTANT", color = CashGold, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Surface(color = CarbonPanel, shape = RoundedCornerShape(4.dp)) {
                Text(
                    text = "Count: $syllables Syllables",
                    color = CashGoldBright,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Punchline generator trigger
        Button(
            onClick = onAddPunchline,
            colors = ButtonDefaults.buttonColors(containerColor = CarbonPanel, contentColor = CashGold),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = "Punchline", modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("SUGGEST PUNCHLINE BAR", fontWeight = FontWeight.Bold, fontSize = 11.sp)
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Lyrics Text Area
        OutlinedTextField(
            value = lyrics,
            onValueChange = onLyricsChange,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = CashGold,
                unfocusedBorderColor = BorderHighlight,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary
            ),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Smart Rhyme Suggestions Bar
        if (rhymes.isNotEmpty()) {
            Text("PHONETIC RHYMES:", color = BattleCyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(rhymes) { rhyme ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = CharcoalSurface,
                        border = androidx.compose.foundation.BorderStroke(1.dp, BattleCyan.copy(alpha = 0.5f)),
                        modifier = Modifier.clickable { onSelectRhyme(rhyme) }
                    ) {
                        Text(
                            text = "+ $rhyme",
                            color = BattleCyan,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StudioMasterExportView(
    tracksCount: Int,
    bpm: Int,
    onBpmChange: (Int) -> Unit,
    masterVol: Float,
    onMasterVolChange: (Float) -> Unit,
    onExportClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("🎛️ MASTER CONSOLE & EXPORT", color = CashGold, fontWeight = FontWeight.Bold, fontSize = 14.sp)

        Card(
            colors = CardDefaults.cardColors(containerColor = GraphiteCard),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("BPM & Project Tempo", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Current BPM", color = TextSecondary, fontSize = 12.sp)
                    Text("$bpm BPM", color = CashGold, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
                Slider(
                    value = bpm.toFloat(),
                    onValueChange = { onBpmChange(it.toInt()) },
                    valueRange = 70f..180f,
                    colors = SliderDefaults.colors(thumbColor = CashGold, activeTrackColor = CashGold)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text("Master Output Fader", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Master Volume", color = TextSecondary, fontSize = 12.sp)
                    Text("${(masterVol * 100).toInt()}%", color = BattleCyan, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
                Slider(
                    value = masterVol,
                    onValueChange = onMasterVolChange,
                    valueRange = 0f..1f,
                    colors = SliderDefaults.colors(thumbColor = BattleCyan, activeTrackColor = BattleCyan)
                )
            }
        }

        Card(
            colors = CardDefaults.cardColors(containerColor = GraphiteCard),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Export Specs", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text("• Multi-Stem Mixdown ($tracksCount Tracks)", color = TextSecondary, fontSize = 12.sp)
                Text("• Format: 44.1 kHz 24-bit Stereo Studio Master", color = TextSecondary, fontSize = 12.sp)
                Text("• Instant 25 CSB Reward on Master Render", color = CashGoldBright, fontSize = 12.sp, fontWeight = FontWeight.Bold)

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = onExportClick,
                    colors = ButtonDefaults.buttonColors(containerColor = CashGold, contentColor = Color.Black),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth().height(46.dp)
                ) {
                    Text("RENDER & EXPORT MASTER DROP", fontWeight = FontWeight.Black, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun RecordingBoothDialog(
    tracks: List<StudioTrack>,
    isRecording: Boolean,
    vuLevel: Float,
    liveWaveform: List<Float>,
    onStartRecord: () -> Unit,
    onSaveTake: (Long) -> Unit,
    onDismiss: () -> Unit
) {
    var selectedTargetTrackId by remember { mutableStateOf(tracks.firstOrNull()?.id ?: 0L) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("🎙️ ", fontSize = 22.sp)
                Text("Human Recording Booth", color = CashGold, fontWeight = FontWeight.Bold)
            }
        },
        text = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Lay down your bars. Authentic vocal input captured directly into the DAW timeline.",
                    color = TextSecondary,
                    fontSize = 12.sp,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Microphone Glow Animation
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(
                            if (isRecording) Brush.radialGradient(listOf(VuRed, Color.Transparent))
                            else Brush.radialGradient(listOf(CashGold, Color.Transparent))
                        )
                        .clickable {
                            if (!isRecording) onStartRecord()
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Mic,
                        contentDescription = "Mic",
                        tint = if (isRecording) Color.White else Color.Black,
                        modifier = Modifier.size(36.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (isRecording) "RECORDING IN PROGRESS..." else "TAP MIC TO DROP VERSE",
                    color = if (isRecording) VuRed else CashGold,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                VuMeterVisualizer(level = vuLevel, modifier = Modifier.width(140.dp))

                Spacer(modifier = Modifier.height(12.dp))

                Text("Target Track Slot:", color = TextSecondary, fontSize = 11.sp)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(tracks) { track ->
                        FilterChip(
                            selected = selectedTargetTrackId == track.id,
                            onClick = { selectedTargetTrackId = track.id },
                            label = { Text(track.name, fontSize = 10.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = CashGold,
                                selectedLabelColor = Color.Black,
                                containerColor = CharcoalSurface,
                                labelColor = TextSecondary
                            )
                        )
                    }
                }
            }
        },
        confirmButton = {
            if (isRecording) {
                Button(
                    onClick = { onSaveTake(selectedTargetTrackId) },
                    colors = ButtonDefaults.buttonColors(containerColor = StudioElectricGreen, contentColor = Color.Black)
                ) {
                    Text("SAVE TAKE", fontWeight = FontWeight.Bold)
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("EXIT BOOTH", color = TextSecondary)
            }
        },
        containerColor = CharcoalSurface,
        shape = RoundedCornerShape(16.dp)
    )
}
