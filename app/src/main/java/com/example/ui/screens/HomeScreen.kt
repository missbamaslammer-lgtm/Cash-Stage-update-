package com.example.ui.screens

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
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.SportsKabaddi
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.model.BattleItem
import com.example.model.TrendingDrop
import com.example.ui.components.GlassmorphicCard
import com.example.ui.components.SectionHeader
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
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.CashStageViewModel
import com.example.viewmodel.NavDestination

@Composable
fun HomeScreen(
    viewModel: CashStageViewModel,
    modifier: Modifier = Modifier
) {
    val battles by viewModel.battles.collectAsStateWithLifecycle()
    val trendingDrops by viewModel.trendingDrops.collectAsStateWithLifecycle()
    val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()
    val crews by viewModel.crews.collectAsStateWithLifecycle()

    var diceOutcome by remember { mutableStateOf<Pair<String, String>?>(null) }
    var selectedDropToBoost by remember { mutableStateOf<TrendingDrop?>(null) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DarkObsidian),
        contentPadding = PaddingValues(bottom = 90.dp)
    ) {
        // Hero Banner with Cash Stage artwork
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.cash_stage_hero),
                    contentDescription = "Cash Stage Hero",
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

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            color = BattleRed,
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = "LIVE BATTLES ACTIVE",
                                color = Color.White,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "👑 QUEEN OF THE 808S",
                            color = CashGold,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Text(
                        text = "Cash Stage Arena",
                        color = TextPrimary,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 0.5.sp
                    )
                    Text(
                        text = "Drop verses, battle anonymous spitters, stack CSB tokens.",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                }
            }
        }

        // "Roll the Dice" High Roller Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.5.dp, Brush.horizontalGradient(listOf(CashGold, BattleRed)), RoundedCornerShape(16.dp))
                    .testTag("roll_the_dice_card"),
                colors = CardDefaults.cardColors(containerColor = GraphiteCard)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Brush.linearGradient(listOf(CashGoldAmber, BattleRed))),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Casino,
                                contentDescription = "Roll Dice",
                                tint = Color.Black,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Roll the Dice",
                                color = CashGoldBright,
                                fontWeight = FontWeight.Black,
                                fontSize = 16.sp
                            )
                            Text(
                                text = "Random high-stakes battle / collab pairing",
                                color = TextSecondary,
                                fontSize = 11.sp
                            )
                        }
                    }

                    Button(
                        onClick = {
                            diceOutcome = viewModel.rollTheDice()
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CashGold,
                            contentColor = Color.Black
                        ),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.testTag("roll_dice_action_button")
                    ) {
                        Text(
                            text = "ROLL",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }

        // Quick Actions Grid (Solo Drop, Collab, Battle, Studio)
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QuickActionTile(
                    title = "Solo Drop",
                    subtitle = "New Track",
                    icon = Icons.Default.RocketLaunch,
                    color = CashGold,
                    modifier = Modifier.weight(1f),
                    onClick = { viewModel.navigateTo(NavDestination.STUDIO) },
                    testTag = "quick_solo_drop"
                )
                QuickActionTile(
                    title = "Battle",
                    subtitle = "Arena Ciphers",
                    icon = Icons.Default.SportsKabaddi,
                    color = BattleRed,
                    modifier = Modifier.weight(1f),
                    onClick = { viewModel.navigateTo(NavDestination.BATTLES) },
                    testTag = "quick_battle"
                )
                QuickActionTile(
                    title = "Collab",
                    subtitle = "Split Royalties",
                    icon = Icons.Default.MusicNote,
                    color = BattleCyan,
                    modifier = Modifier.weight(1f),
                    onClick = { viewModel.navigateTo(NavDestination.COLLAB) },
                    testTag = "quick_collab"
                )
                QuickActionTile(
                    title = "Studio DAW",
                    subtitle = "30 Tracks",
                    icon = Icons.Default.Mic,
                    color = StudioElectricGreen,
                    modifier = Modifier.weight(1f),
                    onClick = { viewModel.navigateTo(NavDestination.STUDIO) },
                    testTag = "quick_studio"
                )
            }
        }

        // Live Feed Hub Shortcuts (L4L & Radio DJ RSVP)
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { viewModel.navigateTo(NavDestination.BATTLES) }
                        .border(1.dp, StudioElectricGreen.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
                    color = CharcoalSurface
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "🎧", fontSize = 20.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text("Listen 4 Listen", color = StudioElectricGreen, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            Text("+25 CSB per review", color = TextSecondary, fontSize = 9.sp)
                        }
                    }
                }

                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { viewModel.navigateTo(NavDestination.BATTLES) }
                        .border(1.dp, BattleCyan.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
                    color = CharcoalSurface
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "📻", fontSize = 20.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text("Radio Live DJ", color = BattleCyan, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            Text("RSVP DJ Sets", color = TextSecondary, fontSize = 9.sp)
                        }
                    }
                }
            }
        }

        // Live Battles Section
        item {
            SectionHeader(
                title = "Live Rap Battles",
                actionText = "View Arena (${battles.size})",
                onActionClick = { viewModel.navigateTo(NavDestination.BATTLES) },
                accentColor = BattleRed
            )
        }

        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(battles) { battle ->
                    HomeBattleCard(
                        battle = battle,
                        onEnterBattle = {
                            viewModel.selectBattle(battle)
                            viewModel.navigateTo(NavDestination.BATTLES)
                        }
                    )
                }
            }
        }

        // Trending Drops Section
        item {
            Spacer(modifier = Modifier.height(12.dp))
            SectionHeader(
                title = "Trending Cash Stage Drops",
                actionText = "Top Billboard",
                onActionClick = {},
                accentColor = CashGold
            )
        }

        items(trendingDrops) { drop ->
            TrendingDropItem(
                drop = drop,
                onLikeClick = { viewModel.toggleLikeTrendingDrop(drop) },
                onBoostClick = { selectedDropToBoost = drop },
                onPlayClick = { viewModel.audioEngine.playSoundEffect("808_BOOM") }
            )
        }

        // Top Crew Leaderboard Section
        item {
            Spacer(modifier = Modifier.height(12.dp))
            SectionHeader(
                title = "Top Crew Power Rankings",
                actionText = "All Crews",
                onActionClick = { viewModel.navigateTo(NavDestination.CREWS) },
                accentColor = BattleCyan
            )
        }

        items(crews.take(2)) { crew ->
            HomeCrewRankingCard(
                crew = crew,
                onClick = { viewModel.navigateTo(NavDestination.CREWS) }
            )
        }
    }

    // Dice Outcome Modal
    diceOutcome?.let { (outcomeTitle, outcomeDesc) ->
        AlertDialog(
            onDismissRequest = { diceOutcome = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "🎲 ", fontSize = 22.sp)
                    Text(
                        text = outcomeTitle,
                        color = CashGold,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }
            },
            text = {
                Text(
                    text = outcomeDesc,
                    color = TextPrimary,
                    fontSize = 14.sp
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        diceOutcome = null
                        if (outcomeTitle.contains("Battle")) viewModel.navigateTo(NavDestination.BATTLES)
                        else if (outcomeTitle.contains("Collab")) viewModel.navigateTo(NavDestination.COLLAB)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CashGold, contentColor = Color.Black)
                ) {
                    Text("JUMP IN", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { diceOutcome = null }) {
                    Text("CLOSE", color = TextSecondary)
                }
            },
            containerColor = GraphiteCard,
            shape = RoundedCornerShape(16.dp)
        )
    }

    // Boost Modal
    selectedDropToBoost?.let { drop ->
        AlertDialog(
            onDismissRequest = { selectedDropToBoost = null },
            title = {
                Text(
                    text = "Boost '${drop.title}'",
                    color = CashGold,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column {
                    Text(
                        text = "Boost this track to the top of the Cash Stage Discovery Feed for 100 CSB.",
                        color = TextPrimary,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Your Balance: ${userProfile.csbBalance} CSB",
                        color = CashGoldBright,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.boostTrack(drop, 100)
                        selectedDropToBoost = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CashGold, contentColor = Color.Black)
                ) {
                    Text("BOOST (100 CSB)", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedDropToBoost = null }) {
                    Text("CANCEL", color = TextSecondary)
                }
            },
            containerColor = GraphiteCard,
            shape = RoundedCornerShape(16.dp)
        )
    }
}

@Composable
fun QuickActionTile(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .border(1.dp, color.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .testTag(testTag),
        color = CharcoalSurface,
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = color,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = title,
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                color = TextMuted,
                fontSize = 9.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun HomeBattleCard(
    battle: BattleItem,
    onEnterBattle: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(260.dp)
            .clip(RoundedCornerShape(16.dp))
            .border(1.dp, BattleRed.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
            .clickable { onEnterBattle() },
        colors = CardDefaults.cardColors(containerColor = GraphiteCard)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = if (battle.isAnonymous) BattleCyanDark else BattleRedDark,
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = if (battle.isAnonymous) "ANONYMOUS" else "LIVE ARENA",
                        color = Color.White,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                    )
                }

                Text(
                    text = "🏆 ${battle.prizePoolCsb} CSB",
                    color = CashGold,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = battle.title,
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "Beat: ${battle.beatName}",
                color = TextMuted,
                fontSize = 11.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Matchup A vs B
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = battle.artistAAvatar, fontSize = 22.sp)
                    Text(
                        text = battle.artistAName,
                        color = CashGold,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                    Text(
                        text = "${battle.artistAVotes} votes",
                        color = TextSecondary,
                        fontSize = 10.sp
                    )
                }

                Text(
                    text = "VS",
                    color = BattleRed,
                    fontWeight = FontWeight.Black,
                    fontSize = 16.sp
                )

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = battle.artistBAvatar, fontSize = 22.sp)
                    Text(
                        text = battle.artistBName,
                        color = BattleCyan,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                    Text(
                        text = "${battle.artistBVotes} votes",
                        color = TextSecondary,
                        fontSize = 10.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = onEnterBattle,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(34.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BattleRed,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text = "ENTER & VOTE",
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp
                )
            }
        }
    }
}

@Composable
fun TrendingDropItem(
    drop: TrendingDrop,
    onLikeClick: () -> Unit,
    onBoostClick: () -> Unit,
    onPlayClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clip(RoundedCornerShape(12.dp))
            .border(1.dp, BorderHighlight.copy(alpha = 0.3f), RoundedCornerShape(12.dp)),
        color = CharcoalSurface
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(GraphiteCard)
                    .clickable { onPlayClick() },
                contentAlignment = Alignment.Center
            ) {
                Text(text = drop.coverEmoji, fontSize = 20.sp)
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = drop.title,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${drop.artistName} • 🎧 ${drop.plays} plays",
                    color = TextSecondary,
                    fontSize = 11.sp
                )
            }

            // Likes
            IconButton(onClick = onLikeClick, modifier = Modifier.size(32.dp)) {
                Icon(
                    imageVector = if (drop.isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Like",
                    tint = if (drop.isLiked) BattleRed else TextMuted,
                    modifier = Modifier.size(18.dp)
                )
            }

            // Boost Button
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = CashGold.copy(alpha = 0.15f),
                border = androidx.compose.foundation.BorderStroke(1.dp, CashGold.copy(alpha = 0.6f)),
                modifier = Modifier
                    .clickable { onBoostClick() }
                    .padding(horizontal = 2.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.FlashOn,
                        contentDescription = "Boost",
                        tint = CashGold,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "BOOST",
                        color = CashGold,
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp
                    )
                }
            }
        }
    }
}

@Composable
fun HomeCrewRankingCard(
    crew: com.example.model.CrewItem,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .border(1.dp, BorderHighlight.copy(alpha = 0.3f), RoundedCornerShape(12.dp)),
        color = GraphiteCard
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(if (crew.rank == 1) CashGold else BattleCyan),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "#${crew.rank}",
                        color = Color.Black,
                        fontWeight = FontWeight.Black,
                        fontSize = 12.sp
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = crew.name,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = crew.tag,
                            color = CashGold,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = "${crew.memberCount} members • ⚔️ ${crew.battlesWon} wins",
                        color = TextSecondary,
                        fontSize = 11.sp
                    )
                }
            }

            Text(
                text = "🪙 ${crew.totalCsbTreasury} CSB",
                color = CashGoldBright,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )
        }
    }
}
