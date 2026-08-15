package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Equalizer
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SportsKabaddi
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.SportsKabaddi
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.VuGreen
import com.example.ui.theme.VuRed
import com.example.ui.theme.VuYellow
import com.example.ui.theme.WaveformActive
import com.example.ui.theme.WaveformInactive
import com.example.viewmodel.NavDestination

@Composable
fun CashStageTopBar(
    title: String,
    csbBalance: Int,
    onWalletClick: () -> Unit,
    onProfileClick: () -> Unit,
    onCrewsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = CharcoalSurface,
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .border(width = 1.dp, color = BorderHighlight.copy(alpha = 0.4f)),
        tonalElevation = 6.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.testTag("app_branding_row")
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(CashGold, CashGoldDark)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "$",
                        color = Color.Black,
                        fontWeight = FontWeight.Black,
                        fontSize = 20.sp
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = title,
                        color = TextPrimary,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 18.sp,
                        letterSpacing = 0.5.sp
                    )
                    Text(
                        text = "V0.0.0.5 • STAGE ARENA",
                        color = CashGold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                // CSB Balance Pill
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = DarkObsidian,
                    border = androidx.compose.foundation.BorderStroke(1.dp, CashGold.copy(alpha = 0.6f)),
                    modifier = Modifier
                        .clickable { onWalletClick() }
                        .testTag("csb_balance_pill")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "🪙",
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "$csbBalance",
                            color = CashGoldBright,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = "CSB",
                            color = TextSecondary,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Crew Icon Button
                IconButton(
                    onClick = onCrewsClick,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(GraphiteCard)
                        .testTag("crews_top_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Group,
                        contentDescription = "Crews",
                        tint = BattleCyan,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Spacer(modifier = Modifier.width(6.dp))

                // Profile Avatar Button
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Brush.radialGradient(listOf(CashGoldAmber, BattleRed)))
                        .clickable { onProfileClick() }
                        .border(1.5.dp, CashGold, CircleShape)
                        .testTag("profile_avatar_button"),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "👑",
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
fun CashStageBottomNavigation(
    currentDestination: NavDestination,
    onNavigate: (NavDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        containerColor = CharcoalSurface,
        contentColor = TextPrimary,
        tonalElevation = 8.dp,
        modifier = modifier
            .navigationBarsPadding()
            .border(1.dp, BorderHighlight.copy(alpha = 0.3f))
    ) {
        val items = listOf(
            Triple(NavDestination.HOME, "Home", Icons.Filled.Home to Icons.Outlined.Home),
            Triple(NavDestination.BATTLES, "Battles", Icons.Filled.SportsKabaddi to Icons.Outlined.SportsKabaddi),
            Triple(NavDestination.STUDIO, "Studio", Icons.Filled.Mic to Icons.Outlined.Mic),
            Triple(NavDestination.COLLAB, "Collab", Icons.Filled.MusicNote to Icons.Outlined.MusicNote),
            Triple(NavDestination.WALLET, "Wallet", Icons.Filled.AccountBalanceWallet to Icons.Outlined.AccountBalanceWallet)
        )

        items.forEach { (destination, label, iconPair) ->
            val selected = currentDestination == destination
            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(destination) },
                icon = {
                    Icon(
                        imageVector = if (selected) iconPair.first else iconPair.second,
                        contentDescription = label,
                        modifier = Modifier.size(24.dp)
                    )
                },
                label = {
                    Text(
                        text = label,
                        fontSize = 11.sp,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Black,
                    selectedTextColor = CashGold,
                    indicatorColor = CashGold,
                    unselectedIconColor = TextSecondary,
                    unselectedTextColor = TextSecondary
                ),
                modifier = Modifier.testTag("nav_item_${label.lowercase()}")
            )
        }
    }
}

@Composable
fun WaveformVisualizer(
    waveformData: List<Int>,
    playbackProgress: Float,
    modifier: Modifier = Modifier,
    barColorActive: Color = WaveformActive,
    barColorInactive: Color = WaveformInactive,
    onSeek: ((Float) -> Unit)? = null
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(DarkObsidian.copy(alpha = 0.7f))
            .then(
                if (onSeek != null) {
                    Modifier.clickable {
                        // Seeking can be triggered
                    }
                } else Modifier
            )
            .padding(horizontal = 8.dp, vertical = 6.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxWidth().fillMaxHeight()) {
            val count = waveformData.size.coerceAtLeast(1)
            val barWidth = (size.width / (count * 1.4f)).coerceIn(3f, 14f)
            val spacing = barWidth * 0.4f
            val maxBarHeight = size.height

            waveformData.forEachIndexed { index, amp ->
                val barProgress = index.toFloat() / count
                val isActive = barProgress <= playbackProgress
                val h = ((amp.toFloat() / 100f) * maxBarHeight).coerceIn(4f, maxBarHeight)
                val left = index * (barWidth + spacing)
                val top = (size.height - h) / 2f

                drawRoundRect(
                    color = if (isActive) barColorActive else barColorInactive,
                    topLeft = Offset(left, top),
                    size = Size(barWidth, h),
                    cornerRadius = CornerRadius(barWidth / 2, barWidth / 2)
                )
            }
        }
    }
}

@Composable
fun VuMeterVisualizer(
    level: Float, // 0.0 to 1.0
    modifier: Modifier = Modifier,
    barsCount: Int = 12
) {
    Row(
        modifier = modifier
            .width(60.dp)
            .height(18.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(DarkObsidian)
            .padding(2.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 0 until barsCount) {
            val threshold = (i + 1).toFloat() / barsCount
            val isLit = level >= threshold
            val barColor = when {
                i > (barsCount * 0.8) -> VuRed
                i > (barsCount * 0.5) -> VuYellow
                else -> VuGreen
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(1.dp))
                    .background(if (isLit) barColor else barColor.copy(alpha = 0.15f))
            )
        }
    }
}

@Composable
fun GlassmorphicCard(
    modifier: Modifier = Modifier,
    borderColor: Color = BorderHighlight,
    backgroundColor: Color = GraphiteCard,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .border(1.dp, borderColor.copy(alpha = 0.5f), RoundedCornerShape(16.dp)),
        color = backgroundColor,
        tonalElevation = 4.dp
    ) {
        content()
    }
}

@Composable
fun SectionHeader(
    title: String,
    actionText: String? = null,
    onActionClick: (() -> Unit)? = null,
    accentColor: Color = CashGold,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(width = 4.dp, height = 16.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(accentColor)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = title,
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                letterSpacing = 0.3.sp
            )
        }

        if (actionText != null && onActionClick != null) {
            Text(
                text = actionText,
                color = accentColor,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                modifier = Modifier
                    .clickable { onActionClick() }
                    .padding(4.dp)
            )
        }
    }
}
