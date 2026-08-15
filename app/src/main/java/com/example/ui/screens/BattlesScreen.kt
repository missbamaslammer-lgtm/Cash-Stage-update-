package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Radio
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.filled.VideocamOff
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
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.model.BattleChatMessage
import com.example.model.BattleItem
import com.example.model.CameraFilterCategory
import com.example.model.CameraFilterItem
import com.example.model.ListenSessionItem
import com.example.model.RadioDjShowItem
import com.example.ui.components.VuMeterVisualizer
import com.example.ui.components.WaveformVisualizer
import com.example.ui.theme.BattleCyan
import com.example.ui.theme.BattleCyanDark
import com.example.ui.theme.BattleRed
import com.example.ui.theme.BattleRedDark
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
fun BattlesScreen(
    viewModel: CashStageViewModel,
    modifier: Modifier = Modifier
) {
    val battles by viewModel.battles.collectAsStateWithLifecycle()
    val selectedBattle by viewModel.selectedBattle.collectAsStateWithLifecycle()
    val activeVerse by viewModel.selectedVerse.collectAsStateWithLifecycle()
    val activeChats by viewModel.activeBattleChats.collectAsStateWithLifecycle()
    val isAudioPlaying by viewModel.audioEngine.isPlaying.collectAsStateWithLifecycle()
    val playProgress by viewModel.audioEngine.playbackProgress.collectAsStateWithLifecycle()
    val vuLevel by viewModel.audioEngine.liveVuLevel.collectAsStateWithLifecycle()
    val battleSettings by viewModel.battleRuleSettings.collectAsStateWithLifecycle()
    val listenSessions by viewModel.listenSessions.collectAsStateWithLifecycle()
    val radioShows by viewModel.radioShows.collectAsStateWithLifecycle()
    val selectedFilterItem by viewModel.selectedCameraFilter.collectAsStateWithLifecycle()
    val isFaceTimeActive by viewModel.isVideoFaceTimeLiveActive.collectAsStateWithLifecycle()
    val crewSpitSeconds by viewModel.crewSpitTimer.collectAsStateWithLifecycle()
    val isCrewSpitActive by viewModel.isCrewSpitTimerActive.collectAsStateWithLifecycle()
    val activeSpitter by viewModel.activeCrewSpitter.collectAsStateWithLifecycle()

    var hubTab by remember { mutableIntStateOf(0) } // 0: Live Battles, 1: Listen 4 Listen, 2: Radio DJ Live
    var selectedFilter by remember { mutableStateOf("All Live") }
    var isCreateBattleOpen by remember { mutableStateOf(false) }
    var isSettingsOpen by remember { mutableStateOf(false) }

    val filteredBattles = when (selectedFilter) {
        "Anonymous Cage" -> battles.filter { it.isAnonymous }
        "High Stakes" -> battles.filter { it.entryFeeCsb >= 250 }
        "Finished" -> battles.filter { it.status == "FINISHED" }
        else -> battles
    }

    if (selectedBattle != null) {
        // Full Battle Arena Showdown View (with FaceTime Video & AR Filters)
        BattleArenaShowdownView(
            battle = selectedBattle!!,
            activeVerse = activeVerse,
            onSelectVerse = { viewModel.selectVerse(it) },
            onVote = { choice -> viewModel.castBattleVote(selectedBattle!!.id, choice) },
            onClose = { viewModel.closeBattleDetail() },
            isAudioPlaying = isAudioPlaying,
            onToggleAudio = { viewModel.audioEngine.togglePlayPause() },
            playProgress = playProgress,
            vuLevel = vuLevel,
            chatMessages = activeChats,
            onSendChat = { text, isTip, tipAmt ->
                viewModel.sendBattleChatMessage(selectedBattle!!.id, text, isTip, tipAmt)
            },
            onSoundEffect = { viewModel.audioEngine.playSoundEffect(it) },
            battleSettings = battleSettings,
            selectedFilter = selectedFilterItem,
            onSelectFilter = { viewModel.selectCameraFilter(it) },
            allCameraFilters = viewModel.cameraFilters,
            isFaceTimeActive = isFaceTimeActive,
            onToggleFaceTime = { viewModel.toggleVideoFaceTimeLive(it) },
            crewSpitSeconds = crewSpitSeconds,
            isCrewSpitActive = isCrewSpitActive,
            activeSpitter = activeSpitter,
            onStartCrewTimer = { viewModel.startCrewSpitTimer() },
            onPauseCrewTimer = { viewModel.pauseCrewSpitTimer() },
            onResetCrewTimer = { viewModel.resetCrewSpitTimer() },
            onNextCrewSpitter = { viewModel.nextCrewSpitter() }
        )
    } else {
        // Battle Arena Hub Lobby
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .background(DarkObsidian),
            contentPadding = PaddingValues(bottom = 90.dp)
        ) {
            // Header Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.battle_vs_art),
                        contentDescription = "Battle Showdown",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color.Transparent, DarkObsidian.copy(alpha = 0.95f))
                                )
                            )
                    )

                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    color = BattleRed,
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        text = "ARENA HQ",
                                        color = Color.White,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                if (battleSettings.anonymousVoting) {
                                    Surface(
                                        color = BattleCyanDark,
                                        shape = RoundedCornerShape(4.dp)
                                    ) {
                                        Text(
                                            text = "ANON BALLOT ON",
                                            color = Color.White,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                            Text(
                                text = "Cash Stage Arena",
                                color = CashGoldBright,
                                fontWeight = FontWeight.Black,
                                fontSize = 20.sp,
                                letterSpacing = 1.sp
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = { isSettingsOpen = true },
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .background(CharcoalSurface)
                                    .testTag("battle_settings_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Settings,
                                    contentDescription = "Battle Rules Settings",
                                    tint = CashGold,
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            Button(
                                onClick = { isCreateBattleOpen = true },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = BattleRed,
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.testTag("create_battle_button")
                            ) {
                                Icon(imageVector = Icons.Default.Add, contentDescription = "Create", modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("ENTER", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }

            // Hub Sub-Tabs
            item {
                TabRow(
                    selectedTabIndex = hubTab,
                    containerColor = CharcoalSurface,
                    contentColor = CashGold,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[hubTab]),
                            color = CashGold
                        )
                    }
                ) {
                    Tab(
                        selected = hubTab == 0,
                        onClick = { hubTab = 0 },
                        text = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.Mic, contentDescription = null, modifier = Modifier.size(15.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Live Battles", fontSize = 12.sp, fontWeight = if (hubTab == 0) FontWeight.Bold else FontWeight.Normal)
                            }
                        }
                    )
                    Tab(
                        selected = hubTab == 1,
                        onClick = { hubTab = 1 },
                        text = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.Headphones, contentDescription = null, modifier = Modifier.size(15.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Listen 4 Listen", fontSize = 12.sp, fontWeight = if (hubTab == 1) FontWeight.Bold else FontWeight.Normal)
                            }
                        }
                    )
                    Tab(
                        selected = hubTab == 2,
                        onClick = { hubTab = 2 },
                        text = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.Radio, contentDescription = null, modifier = Modifier.size(15.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Radio Live DJ", fontSize = 12.sp, fontWeight = if (hubTab == 2) FontWeight.Bold else FontWeight.Normal)
                            }
                        }
                    )
                }
            }

            when (hubTab) {
                0 -> {
                    // LIVE BATTLES TAB
                    // Filters
                    item {
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val filters = listOf("All Live", "Anonymous Cage", "High Stakes", "Finished")
                            items(filters) { filter ->
                                FilterChip(
                                    selected = selectedFilter == filter,
                                    onClick = { selectedFilter = filter },
                                    label = { Text(filter, fontSize = 12.sp) },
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

                    // Battles List
                    items(filteredBattles) { battle ->
                        BattleListCard(
                            battle = battle,
                            onOpenBattle = { viewModel.selectBattle(battle) },
                            onVote = { choice -> viewModel.castBattleVote(battle.id, choice) }
                        )
                    }
                }

                1 -> {
                    // LISTEN 4 LISTEN & LISTEN NOW SESSIONS TAB
                    item {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Surface(
                                color = StudioElectricGreen.copy(alpha = 0.12f),
                                shape = RoundedCornerShape(12.dp),
                                border = androidx.compose.foundation.BorderStroke(1.dp, StudioElectricGreen.copy(alpha = 0.4f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(imageVector = Icons.Default.Headphones, contentDescription = null, tint = StudioElectricGreen, modifier = Modifier.size(24.dp))
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = "LISTEN 4 LISTEN (L4L) EXCHANGE",
                                            color = StudioElectricGreen,
                                            fontWeight = FontWeight.Black,
                                            fontSize = 12.sp
                                        )
                                        Text(
                                            text = "Trade honest feedback on rough takes. Earn +25 to +50 CSB per review completed!",
                                            color = TextSecondary,
                                            fontSize = 11.sp
                                        )
                                    }
                                }
                            }
                        }
                    }

                    items(listenSessions) { session ->
                        ListenSessionCard(
                            session = session,
                            onReview = { rating, comment ->
                                viewModel.completeL4LSession(session, rating, comment)
                            },
                            onPlay = {
                                viewModel.audioEngine.togglePlayPause()
                            }
                        )
                    }
                }

                2 -> {
                    // RADIO LIVE FEED DJ & RSVP TAB
                    item {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Surface(
                                color = BattleCyanDark.copy(alpha = 0.4f),
                                shape = RoundedCornerShape(12.dp),
                                border = androidx.compose.foundation.BorderStroke(1.dp, BattleCyan.copy(alpha = 0.5f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(imageVector = Icons.Default.Radio, contentDescription = null, tint = BattleCyan, modifier = Modifier.size(28.dp))
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(
                                            text = "24/7 CASH STAGE RADIO FM",
                                            color = BattleCyan,
                                            fontWeight = FontWeight.Black,
                                            fontSize = 14.sp
                                        )
                                        Text(
                                            text = "Live DJ mixing, unreleased world premieres & RSVP set reminders",
                                            color = TextSecondary,
                                            fontSize = 11.sp
                                        )
                                    }
                                }
                            }
                        }
                    }

                    items(radioShows) { show ->
                        RadioDjShowCard(
                            show = show,
                            onToggleRsvp = { viewModel.toggleRadioRsvp(show) },
                            onPlayLive = { viewModel.audioEngine.playSoundEffect("AIRHORN") }
                        )
                    }
                }
            }
        }
    }

    // Battle Rules & Configurations Sheet Dialog
    if (isSettingsOpen) {
        BattleSettingsDialog(
            settings = battleSettings,
            onDismiss = { isSettingsOpen = false },
            onToggleAnonymous = { viewModel.toggleAnonymousVoting() },
            onToggleCrewInvites = { viewModel.toggleCrewInvites() },
            onToggleVideoFaceTime = { viewModel.toggleVideoLiveBattles() },
            onToggleAudioBattles = { viewModel.toggleAudioBattlesLive() },
            onToggleAllOther = { viewModel.toggleAllOtherBattles() },
            onToggleCrew35sRelay = { viewModel.toggleCrew35sSpitRelay() }
        )
    }

    // Create Battle Dialog
    if (isCreateBattleOpen) {
        CreateBattleDialog(
            onDismiss = { isCreateBattleOpen = false },
            onCreate = { title, beat, bpm, entry, isAnon, verse ->
                viewModel.createBattle(title, beat, bpm, entry, isAnon, verse)
                isCreateBattleOpen = false
            }
        )
    }
}

@Composable
fun BattleVotingComponent(
    battle: BattleItem,
    onVote: (String) -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val totalVotes = (battle.artistAVotes + battle.artistBVotes).coerceAtLeast(1)
    val percentA = ((battle.artistAVotes.toFloat() / totalVotes) * 100).toInt()
    val percentB = 100 - percentA

    Column(modifier = modifier.fillMaxWidth()) {
        // Stats Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "${battle.artistAName.take(12)}: $percentA%",
                    color = CashGold,
                    fontWeight = FontWeight.Bold,
                    fontSize = if (compact) 11.sp else 12.sp
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "(${battle.artistAVotes} votes)",
                    color = TextSecondary,
                    fontSize = 10.sp
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "(${battle.artistBVotes} votes)",
                    color = TextSecondary,
                    fontSize = 10.sp
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "$percentB% :${battle.artistBName.take(12)}",
                    color = BattleCyan,
                    fontWeight = FontWeight.Bold,
                    fontSize = if (compact) 11.sp else 12.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Progress Bar
        LinearProgressIndicator(
            progress = { battle.artistAVotes.toFloat() / totalVotes },
            modifier = Modifier
                .fillMaxWidth()
                .height(if (compact) 6.dp else 8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = CashGold,
            trackColor = BattleCyan
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Action Buttons or Lock Notification
        if (battle.userVotedArtist == null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { onVote("A") },
                    colors = ButtonDefaults.buttonColors(containerColor = CashGold, contentColor = Color.Black),
                    modifier = Modifier
                        .weight(1f)
                        .height(if (compact) 34.dp else 42.dp)
                        .testTag("vote_btn_artist_a_${battle.id}"),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "VOTE ${battle.artistAName.take(9).uppercase()}",
                        fontWeight = FontWeight.Black,
                        fontSize = if (compact) 10.sp else 11.sp
                    )
                }

                Button(
                    onClick = { onVote("B") },
                    colors = ButtonDefaults.buttonColors(containerColor = BattleCyan, contentColor = Color.Black),
                    modifier = Modifier
                        .weight(1f)
                        .height(if (compact) 34.dp else 42.dp)
                        .testTag("vote_btn_artist_b_${battle.id}"),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "VOTE ${battle.artistBName.take(9).uppercase()}",
                        fontWeight = FontWeight.Black,
                        fontSize = if (compact) 10.sp else 11.sp
                    )
                }
            }
        } else {
            val votedName = if (battle.userVotedArtist == "A") battle.artistAName else battle.artistBName
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("vote_locked_badge_${battle.id}"),
                color = StudioElectricGreen.copy(alpha = 0.12f),
                shape = RoundedCornerShape(8.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, StudioElectricGreen.copy(alpha = 0.6f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Vote Locked in Database",
                        tint = StudioElectricGreen,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "VOTE LOCKED • $votedName (+10 CSB REWARD CREDITED)",
                        color = StudioElectricGreen,
                        fontSize = if (compact) 10.sp else 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun BattleListCard(
    battle: BattleItem,
    onOpenBattle: () -> Unit,
    onVote: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(16.dp))
            .border(1.dp, if (battle.isAnonymous) BattleCyan.copy(alpha = 0.4f) else BattleRed.copy(alpha = 0.4f), RoundedCornerShape(16.dp))
            .clickable { onOpenBattle() }
            .testTag("battle_card_${battle.id}"),
        colors = CardDefaults.cardColors(containerColor = GraphiteCard)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = if (battle.isAnonymous) BattleCyanDark else BattleRedDark,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = if (battle.isAnonymous) "ANONYMOUS CAGE" else "LIVE ARENA",
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "👀 ${battle.totalSpectators} live",
                        color = TextMuted,
                        fontSize = 11.sp
                    )
                }

                Text(
                    text = "🏆 ${battle.prizePoolCsb} CSB POOL",
                    color = CashGoldBright,
                    fontWeight = FontWeight.Black,
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = battle.title,
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(
                text = "Instrumental: ${battle.beatName} (${battle.bpm} BPM)",
                color = TextSecondary,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Split Matchup View
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(DarkObsidian)
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Artist A
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Text(text = battle.artistAAvatar, fontSize = 24.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = battle.artistAName,
                            color = CashGold,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${battle.artistAVotes} Votes",
                            color = TextSecondary,
                            fontSize = 11.sp
                        )
                    }
                }

                Text(
                    text = "VS",
                    color = BattleRed,
                    fontWeight = FontWeight.Black,
                    fontSize = 18.sp,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                // Artist B
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.End) {
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = battle.artistBName,
                            color = BattleCyan,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${battle.artistBVotes} Votes",
                            color = TextSecondary,
                            fontSize = 11.sp
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = battle.artistBAvatar, fontSize = 24.sp)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Voting Component inside Card
            BattleVotingComponent(
                battle = battle,
                onVote = onVote,
                compact = true
            )
        }
    }
}

@Composable
fun BattleArenaShowdownView(
    battle: BattleItem,
    activeVerse: String,
    onSelectVerse: (String) -> Unit,
    onVote: (String) -> Unit,
    onClose: () -> Unit,
    isAudioPlaying: Boolean,
    onToggleAudio: () -> Unit,
    playProgress: Float,
    vuLevel: Float,
    chatMessages: List<BattleChatMessage>,
    onSendChat: (String, Boolean, Int) -> Unit,
    onSoundEffect: (String) -> Unit,
    battleSettings: com.example.model.BattleRuleSettings,
    selectedFilter: CameraFilterItem?,
    onSelectFilter: (CameraFilterItem?) -> Unit,
    allCameraFilters: List<CameraFilterItem>,
    isFaceTimeActive: Boolean,
    onToggleFaceTime: (Boolean) -> Unit,
    crewSpitSeconds: Int,
    isCrewSpitActive: Boolean,
    activeSpitter: String,
    onStartCrewTimer: () -> Unit,
    onPauseCrewTimer: () -> Unit,
    onResetCrewTimer: () -> Unit,
    onNextCrewSpitter: () -> Unit
) {
    var chatInputText by remember { mutableStateOf("") }
    var selectedFilterCategory by remember { mutableStateOf(CameraFilterCategory.ALL) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkObsidian)
            .testTag("battle_showdown_view"),
        contentPadding = PaddingValues(bottom = 90.dp)
    ) {
        // Top Arena Bar
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CharcoalSurface)
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onClose) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = TextPrimary)
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = battle.title,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                    Text(
                        text = "🏆 ${battle.prizePoolCsb} CSB PRIZE POOL",
                        color = CashGoldBright,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                // FaceTime Video Toggle
                IconButton(
                    onClick = { onToggleFaceTime(!isFaceTimeActive) },
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(if (isFaceTimeActive) StudioElectricGreen else CarbonPanel)
                ) {
                    Icon(
                        imageVector = if (isFaceTimeActive) Icons.Default.Videocam else Icons.Default.VideocamOff,
                        contentDescription = "FaceTime Video Mode",
                        tint = if (isFaceTimeActive) Color.Black else TextPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }

        // FaceTime Live Video Split Screen (If Active)
        if (isFaceTimeActive) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(CarbonPanel)
                        .border(1.dp, StudioElectricGreen.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
                        .padding(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(BattleRed)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "FACETIME LIVE SPLIT FEED 🔴",
                                color = Color.White,
                                fontWeight = FontWeight.Black,
                                fontSize = 11.sp
                            )
                        }

                        if (selectedFilter != null) {
                            Surface(
                                color = CashGoldDark,
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = "FILTER: ${selectedFilter.emoji} ${selectedFilter.name.uppercase()}",
                                    color = Color.White,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Split-Screen Video Feed Simulation with AR Filter Overlays
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Left Feed (Artist A - User / Slammer)
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxSize()
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color(0xFF1E2430), Color(0xFF0F1118))
                                    )
                                )
                                .border(2.dp, CashGold.copy(alpha = 0.7f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                // AR Overlay Graphic
                                if (selectedFilter != null && selectedFilter.id != "filter_none") {
                                    Text(
                                        text = selectedFilter.emoji,
                                        fontSize = 32.sp,
                                        modifier = Modifier.padding(bottom = 4.dp)
                                    )
                                }
                                Text(text = battle.artistAAvatar, fontSize = 36.sp)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = battle.artistAName,
                                    color = CashGold,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp
                                )
                            }

                            // Watermark / Filter indicator
                            if (selectedFilter != null && selectedFilter.id != "filter_none") {
                                Surface(
                                    color = Color.Black.copy(alpha = 0.6f),
                                    shape = RoundedCornerShape(4.dp),
                                    modifier = Modifier
                                        .align(Alignment.BottomCenter)
                                        .padding(bottom = 6.dp)
                                ) {
                                    Text(
                                        text = selectedFilter.visualDescription.take(24) + "...",
                                        color = StudioElectricGreen,
                                        fontSize = 8.sp,
                                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }

                        // Right Feed (Artist B - Opponent)
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxSize()
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color(0xFF281822), Color(0xFF110A0F))
                                    )
                                )
                                .border(2.dp, BattleCyan.copy(alpha = 0.7f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(text = battle.artistBAvatar, fontSize = 36.sp)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = battle.artistBName,
                                    color = BattleCyan,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp
                                )
                            }

                            Surface(
                                color = Color.Black.copy(alpha = 0.6f),
                                shape = RoundedCornerShape(4.dp),
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .padding(bottom = 6.dp)
                            ) {
                                Text(
                                    text = "Remote FaceTime Node",
                                    color = TextSecondary,
                                    fontSize = 8.sp,
                                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Camera Filters Bar: Makeup, Hats, Black Mask, Designer Shirt, Detail, Dental, Eyelashes
                    Text(
                        text = "LIVE AR CAMERA FILTERS & OVERLAYS",
                        color = CashGold,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    // Filter Categories Selector
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        items(CameraFilterCategory.values()) { cat ->
                            val isSelected = selectedFilterCategory == cat
                            Surface(
                                modifier = Modifier.clickable { selectedFilterCategory = cat },
                                color = if (isSelected) CashGold else CharcoalSurface,
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = cat.name.replace("_", " "),
                                    color = if (isSelected) Color.Black else TextSecondary,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Filters List
                    val displayedFilters = if (selectedFilterCategory == CameraFilterCategory.ALL) {
                        allCameraFilters
                    } else {
                        allCameraFilters.filter { it.category == selectedFilterCategory }
                    }

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(displayedFilters) { filter ->
                            val isChosen = selectedFilter?.id == filter.id
                            Card(
                                modifier = Modifier
                                    .width(110.dp)
                                    .clickable { onSelectFilter(if (isChosen) null else filter) },
                                shape = RoundedCornerShape(10.dp),
                                colors = CardDefaults.cardColors(containerColor = if (isChosen) GraphiteCard else CharcoalSurface),
                                border = if (isChosen) androidx.compose.foundation.BorderStroke(2.dp, CashGold) else null
                            ) {
                                Column(
                                    modifier = Modifier.padding(8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(text = filter.emoji, fontSize = 24.sp)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = filter.name,
                                        color = if (isChosen) CashGoldBright else TextPrimary,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Crew 35 Seconds Spit Relay Panel (When Enabled in Rules)
        if (battleSettings.crew35sSpitRelayEnabled) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = CarbonPanel),
                    border = androidx.compose.foundation.BorderStroke(1.dp, StudioElectricGreen.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.Timer, contentDescription = null, tint = StudioElectricGreen, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "CREW 35-SECOND SPIT RELAY",
                                    color = StudioElectricGreen,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 12.sp
                                )
                            }

                            Text(
                                text = "${crewSpitSeconds}s",
                                color = if (crewSpitSeconds <= 5) BattleRed else CashGoldBright,
                                fontWeight = FontWeight.Black,
                                fontSize = 18.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        LinearProgressIndicator(
                            progress = { crewSpitSeconds / 35f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = if (crewSpitSeconds <= 5) BattleRed else StudioElectricGreen,
                            trackColor = DarkObsidian
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "ACTIVE SPITTER: $activeSpitter",
                            color = TextPrimary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = {
                                    if (isCrewSpitActive) onPauseCrewTimer() else onStartCrewTimer()
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isCrewSpitActive) BattleRed else StudioElectricGreen,
                                    contentColor = Color.Black
                                ),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(if (isCrewSpitActive) "PAUSE 35s" else "START 35s SPIT", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            }

                            Button(
                                onClick = onNextCrewSpitter,
                                colors = ButtonDefaults.buttonColors(containerColor = CashGold, contentColor = Color.Black),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("NEXT MEMBER", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            }
                        }
                    }
                }
            }
        }

        // Verse Selection & Lyrics Audio Player
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = GraphiteCard)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { onSelectVerse("A") },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (activeVerse == "A") CashGold else CharcoalSurface,
                                contentColor = if (activeVerse == "A") Color.Black else TextPrimary
                            ),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("${battle.artistAAvatar} ${battle.artistAName}", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }

                        Button(
                            onClick = { onSelectVerse("B") },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (activeVerse == "B") BattleCyan else CharcoalSurface,
                                contentColor = if (activeVerse == "B") Color.Black else TextPrimary
                            ),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("${battle.artistBAvatar} ${battle.artistBName}", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Verse Lyrics Display
                    val verseText = if (activeVerse == "A") battle.artistAVerse else battle.artistBVerse
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = DarkObsidian,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = "16-BAR SHOWDOWN VERSE:",
                                color = if (activeVerse == "A") CashGold else BattleCyan,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = verseText,
                                color = TextPrimary,
                                fontSize = 13.sp,
                                lineHeight = 20.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Audio Playback Bar
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = onToggleAudio,
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(if (activeVerse == "A") CashGold else BattleCyan)
                        ) {
                            Icon(
                                imageVector = if (isAudioPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                contentDescription = "Play Verse",
                                tint = Color.Black
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            LinearProgressIndicator(
                                progress = { playProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp)),
                                color = if (activeVerse == "A") CashGold else BattleCyan,
                                trackColor = DarkObsidian
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Live Master Playback • Instrumental: ${battle.beatName}",
                                color = TextMuted,
                                fontSize = 10.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Live Voting Component
                    BattleVotingComponent(
                        battle = battle,
                        onVote = onVote,
                        compact = false
                    )
                }
            }
        }

        // Live Cipher Chat & Tips Stream
        item {
            Text(
                text = "LIVE CIPHER CHAT & CSB TIPS",
                color = CashGold,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }

        items(chatMessages) { chat ->
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 3.dp),
                color = if (chat.isTip) CashGoldDark.copy(alpha = 0.25f) else CharcoalSurface,
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (chat.isTip) {
                        Text(text = "🪙", fontSize = 16.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                    Text(
                        text = chat.senderName,
                        color = if (chat.isTip) CashGold else BattleCyan,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = chat.text,
                        color = TextPrimary,
                        fontSize = 12.sp,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Chat Input & Tip Thrower
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = chatInputText,
                    onValueChange = { chatInputText = it },
                    placeholder = { Text("Spit your comment in the cipher...", fontSize = 12.sp, color = TextMuted) },
                    modifier = Modifier.weight(1f),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CashGold,
                        unfocusedBorderColor = BorderHighlight,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.width(6.dp))

                // Tip 50 CSB Button
                Button(
                    onClick = {
                        onSendChat("DROPPED 50 CSB TIP! 🔥🔥", true, 50)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CashGold, contentColor = Color.Black),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp)
                ) {
                    Text("TIP 50", fontWeight = FontWeight.Black, fontSize = 10.sp)
                }

                Spacer(modifier = Modifier.width(4.dp))

                IconButton(
                    onClick = {
                        if (chatInputText.isNotBlank()) {
                            onSendChat(chatInputText, false, 0)
                            chatInputText = ""
                        }
                    },
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(BattleRed)
                ) {
                    Icon(imageVector = Icons.Default.Send, contentDescription = "Send", tint = Color.White, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
fun ListenSessionCard(
    session: ListenSessionItem,
    onReview: (Int, String) -> Unit,
    onPlay: () -> Unit
) {
    var isReviewing by remember { mutableStateOf(false) }
    var userRating by remember { mutableIntStateOf(5) }
    var reviewFeedback by remember { mutableStateOf("Heavy drums, crisp cadence and authentic southern energy!") }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = GraphiteCard),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderHighlight)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = if (session.type == "L4L") StudioPurple else BattleRed,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = if (session.type == "L4L") "LISTEN 4 LISTEN" else "LISTEN NOW LIVE 🔴",
                            color = Color.White,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "🎧 ${session.listenersCount} listeners",
                        color = TextSecondary,
                        fontSize = 11.sp
                    )
                }

                Surface(
                    color = CashGoldDark.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = "+${session.rewardCsb} CSB REWARD",
                        color = CashGoldBright,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = session.title,
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )

            Text(
                text = "Track: ${session.trackTitle} • ${session.genre} (Artist: ${session.artistName})",
                color = TextSecondary,
                fontSize = 12.sp
            )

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
                    Icon(imageVector = Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("PLAY SNIPPET", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }

                if (!session.hasReviewed) {
                    Button(
                        onClick = { isReviewing = !isReviewing },
                        colors = ButtonDefaults.buttonColors(containerColor = StudioElectricGreen, contentColor = Color.Black),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("REVIEW & EARN", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                } else {
                    Surface(
                        color = StudioElectricGreen.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "✓ REVIEWED (+${session.rewardCsb} CSB)",
                            color = StudioElectricGreen,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(8.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            if (isReviewing && !session.hasReviewed) {
                Spacer(modifier = Modifier.height(10.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(DarkObsidian)
                        .padding(10.dp)
                ) {
                    Text(text = "Rating (1 - 5 Stars): $userRating Stars", color = CashGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Slider(
                        value = userRating.toFloat(),
                        onValueChange = { userRating = it.toInt() },
                        valueRange = 1f..5f,
                        steps = 3,
                        colors = SliderDefaults.colors(thumbColor = CashGold, activeTrackColor = CashGold)
                    )

                    OutlinedTextField(
                        value = reviewFeedback,
                        onValueChange = { reviewFeedback = it },
                        label = { Text("Peer Feedback", color = TextSecondary, fontSize = 11.sp) },
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CashGold, focusedTextColor = TextPrimary),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = {
                            onReview(userRating, reviewFeedback)
                            isReviewing = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = StudioElectricGreen, contentColor = Color.Black),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("SUBMIT REVIEW & CLAIM ${session.rewardCsb} CSB", fontWeight = FontWeight.Black)
                    }
                }
            }
        }
    }
}

@Composable
fun RadioDjShowCard(
    show: RadioDjShowItem,
    onToggleRsvp: () -> Unit,
    onPlayLive: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = GraphiteCard),
        border = androidx.compose.foundation.BorderStroke(1.dp, if (show.isLive) BattleCyan else BorderHighlight)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = show.djAvatar, fontSize = 22.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = show.showName,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "DJ: ${show.djName} • ${show.radioFrequency}",
                            color = CashGold,
                            fontSize = 11.sp
                        )
                    }
                }

                Surface(
                    color = if (show.isLive) BattleRed else CharcoalSurface,
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = show.timeSlot,
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = DarkObsidian,
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.Default.GraphicEq, contentDescription = null, tint = BattleCyan, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "SPINNING: ${show.currentlySpinning}",
                        color = TextSecondary,
                        fontSize = 11.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onPlayLive,
                    colors = ButtonDefaults.buttonColors(containerColor = BattleCyan, contentColor = Color.Black),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(imageVector = Icons.Default.Radio, contentDescription = null, modifier = Modifier.size(15.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("TUNE IN LIVE", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = onToggleRsvp,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (show.hasRsvpd) StudioElectricGreen else CharcoalSurface,
                        contentColor = if (show.hasRsvpd) Color.Black else TextPrimary
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = if (show.hasRsvpd) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                        contentDescription = null,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (show.hasRsvpd) "RSVP'D ✓" else "RSVP DJ SET", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun BattleSettingsDialog(
    settings: com.example.model.BattleRuleSettings,
    onDismiss: () -> Unit,
    onToggleAnonymous: () -> Unit,
    onToggleCrewInvites: () -> Unit,
    onToggleVideoFaceTime: () -> Unit,
    onToggleAudioBattles: () -> Unit,
    onToggleAllOther: () -> Unit,
    onToggleCrew35sRelay: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.Settings, contentDescription = null, tint = CashGold)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Battle Arena Rules & Controls", color = CashGold, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            }
        },
        text = {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Configure live battle mechanics, invite gates, FaceTime video, and crew 35s relay switches.",
                    color = TextSecondary,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Toggle 1: Anonymous voting
                SettingToggleRow(
                    title = "Anonymous Voting",
                    description = "Mask judge user handles & vote privately",
                    checked = settings.anonymousVoting,
                    onCheckedChange = { onToggleAnonymous() },
                    activeColor = BattleCyan
                )

                // Toggle 2: Crew invites on/off
                SettingToggleRow(
                    title = "Crew Invites",
                    description = "Allow syndicate & crew battle invitations",
                    checked = settings.crewInvitesEnabled,
                    onCheckedChange = { onToggleCrewInvites() },
                    activeColor = CashGold
                )

                // Toggle 3: Video/Audio battles on/off (FaceTime style)
                SettingToggleRow(
                    title = "FaceTime Video Live Battles",
                    description = "Split-screen camera & AR overlays",
                    checked = settings.videoLiveBattlesEnabled,
                    onCheckedChange = { onToggleVideoFaceTime() },
                    activeColor = StudioElectricGreen
                )

                // Toggle 4: Audio battles live on/off
                SettingToggleRow(
                    title = "Audio Battles Live",
                    description = "Real-time streaming audio microphone cipher",
                    checked = settings.audioBattlesLiveEnabled,
                    onCheckedChange = { onToggleAudioBattles() },
                    activeColor = CashGold
                )

                // Toggle 5: All other battles on/off
                SettingToggleRow(
                    title = "All Other Battles",
                    description = "Open freestyle, casual & beat tournaments",
                    checked = settings.allOtherBattlesEnabled,
                    onCheckedChange = { onToggleAllOther() },
                    activeColor = BattleRed
                )

                // Toggle 6: Crew battling other crew 35s spit relay
                SettingToggleRow(
                    title = "Crew 35s Spit Relay Battle",
                    description = "Each crew member gets exactly 35s to spit",
                    checked = settings.crew35sSpitRelayEnabled,
                    onCheckedChange = { onToggleCrew35sRelay() },
                    activeColor = StudioPurple
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = CashGold, contentColor = Color.Black)
            ) {
                Text("DONE", fontWeight = FontWeight.Bold)
            }
        },
        containerColor = GraphiteCard,
        shape = RoundedCornerShape(16.dp)
    )
}

@Composable
fun SettingToggleRow(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    activeColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text(text = description, color = TextMuted, fontSize = 10.sp)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = activeColor,
                checkedTrackColor = activeColor.copy(alpha = 0.4f),
                uncheckedTrackColor = DarkObsidian
            )
        )
    }
}

@Composable
fun CreateBattleDialog(
    onDismiss: () -> Unit,
    onCreate: (String, String, Int, Int, Boolean, String) -> Unit
) {
    var title by remember { mutableStateOf("Friday Night 808 Throwdown") }
    var beatName by remember { mutableStateOf("Midnight Mayhem (142 BPM)") }
    var bpm by remember { mutableIntStateOf(142) }
    var entryFee by remember { mutableIntStateOf(250) }
    var isAnonymous by remember { mutableStateOf(false) }
    var verseText by remember { mutableStateOf("Stepped on the Cash Stage, bars cold like titanium,\nReady to pack out the whole stadium!") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Enter Battle Arena",
                color = CashGold,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Battle Title", color = TextSecondary) },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CashGold, focusedTextColor = TextPrimary),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = beatName,
                    onValueChange = { beatName = it },
                    label = { Text("Instrumental Beat", color = TextSecondary) },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CashGold, focusedTextColor = TextPrimary),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(text = "Entry Fee: $entryFee CSB (Prize Pool: ${(entryFee * 1.8).toInt()} CSB)", color = CashGoldBright, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Slider(
                    value = entryFee.toFloat(),
                    onValueChange = { entryFee = it.toInt() },
                    valueRange = 50f..1000f,
                    steps = 19,
                    colors = SliderDefaults.colors(thumbColor = CashGold, activeTrackColor = CashGold)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Anonymous Masked Mode", color = TextPrimary, fontSize = 13.sp)
                    Switch(
                        checked = isAnonymous,
                        onCheckedChange = { isAnonymous = it },
                        colors = SwitchDefaults.colors(checkedThumbColor = BattleCyan)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = verseText,
                    onValueChange = { verseText = it },
                    label = { Text("Your 16-Bar Verse", color = TextSecondary) },
                    minLines = 3,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CashGold, focusedTextColor = TextPrimary),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onCreate(title, beatName, bpm, entryFee, isAnonymous, verseText) },
                colors = ButtonDefaults.buttonColors(containerColor = BattleRed, contentColor = Color.White)
            ) {
                Text("LOCK IN BATTLE", fontWeight = FontWeight.Bold)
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
