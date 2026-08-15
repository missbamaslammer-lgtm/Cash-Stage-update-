package com.example

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SportsKabaddi
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.BattlesScreen
import com.example.ui.screens.CollabScreen
import com.example.ui.screens.CrewsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.StudioScreen
import com.example.ui.screens.WalletScreen
import com.example.ui.theme.BattleCyan
import com.example.ui.theme.BattleRed
import com.example.ui.theme.BorderHighlight
import com.example.ui.theme.CashGold
import com.example.ui.theme.CashGoldAmber
import com.example.ui.theme.CashGoldBright
import com.example.ui.theme.CharcoalSurface
import com.example.ui.theme.DarkObsidian
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.StudioElectricGreen
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.CashStageViewModel
import com.example.viewmodel.NavDestination

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                CashStageApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CashStageApp(
    viewModel: CashStageViewModel = viewModel()
) {
    val context = LocalContext.current
    val currentDestination by viewModel.currentDestination.collectAsStateWithLifecycle()
    val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()

    // Audio record permission request
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { _ -> }

    LaunchedEffect(Unit) {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkObsidian),
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "👑", fontSize = 18.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "CASH STAGE",
                                    color = CashGoldBright,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 16.sp,
                                    letterSpacing = 1.sp
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Surface(
                                    color = BattleRed,
                                    shape = RoundedCornerShape(3.dp)
                                ) {
                                    Text(
                                        text = "v0.0.0.6",
                                        color = Color.White,
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 3.dp, vertical = 1.dp)
                                    )
                                }
                            }
                            Text(
                                text = "MISS BAMA SLAMMER",
                                color = CashGoldAmber,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.5.sp
                            )
                        }
                    }
                },
                actions = {
                    // Quick CSB Balance Pill
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = CharcoalSurface,
                        border = androidx.compose.foundation.BorderStroke(1.dp, CashGold.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .clickable { viewModel.navigateTo(NavDestination.WALLET) }
                            .padding(end = 8.dp)
                            .testTag("top_bar_csb_pill")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = "🪙", fontSize = 12.sp)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${userProfile.csbBalance} CSB",
                                color = CashGoldBright,
                                fontWeight = FontWeight.Black,
                                fontSize = 12.sp
                            )
                        }
                    }

                    // Crews shortcut
                    IconButton(
                        onClick = { viewModel.navigateTo(NavDestination.CREWS) },
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Groups,
                            contentDescription = "Crews",
                            tint = if (currentDestination == NavDestination.CREWS) CashGold else TextSecondary,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    // Profile Avatar Button
                    Box(
                        modifier = Modifier
                            .padding(end = 12.dp)
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(CharcoalSurface)
                            .border(1.5.dp, if (currentDestination == NavDestination.PROFILE) CashGold else BorderHighlight, CircleShape)
                            .clickable { viewModel.navigateTo(NavDestination.PROFILE) }
                            .testTag("top_bar_profile_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = userProfile.avatar, fontSize = 18.sp)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkObsidian,
                    titleContentColor = CashGold
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = CharcoalSurface,
                tonalElevation = 8.dp,
                modifier = Modifier
                    .border(1.dp, BorderHighlight.copy(alpha = 0.5f))
                    .testTag("bottom_nav_bar")
            ) {
                val navItems = listOf(
                    NavigationItemData("Home", NavDestination.HOME, Icons.Default.Home, "nav_home"),
                    NavigationItemData("Battles", NavDestination.BATTLES, Icons.Default.SportsKabaddi, "nav_battles"),
                    NavigationItemData("Studio DAW", NavDestination.STUDIO, Icons.Default.GraphicEq, "nav_studio"),
                    NavigationItemData("Collab", NavDestination.COLLAB, Icons.Default.MusicNote, "nav_collab"),
                    NavigationItemData("Wallet", NavDestination.WALLET, Icons.Default.AccountBalanceWallet, "nav_wallet")
                )

                navItems.forEach { item ->
                    val isSelected = currentDestination == item.destination
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { viewModel.navigateTo(item.destination) },
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.label,
                                modifier = Modifier.size(22.dp)
                            )
                        },
                        label = {
                            Text(
                                text = item.label,
                                fontSize = 10.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = CashGoldBright,
                            selectedTextColor = CashGoldBright,
                            indicatorColor = CashGold.copy(alpha = 0.2f),
                            unselectedIconColor = TextMuted,
                            unselectedTextColor = TextMuted
                        ),
                        modifier = Modifier.testTag(item.testTag)
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(DarkObsidian)
        ) {
            when (currentDestination) {
                NavDestination.HOME -> HomeScreen(viewModel = viewModel)
                NavDestination.BATTLES -> BattlesScreen(viewModel = viewModel)
                NavDestination.STUDIO -> StudioScreen(viewModel = viewModel)
                NavDestination.COLLAB -> CollabScreen(viewModel = viewModel)
                NavDestination.WALLET -> WalletScreen(viewModel = viewModel)
                NavDestination.PROFILE -> ProfileScreen(viewModel = viewModel)
                NavDestination.CREWS -> CrewsScreen(viewModel = viewModel)
                NavDestination.CHAT -> BattlesScreen(viewModel = viewModel)
            }
        }
    }
}

data class NavigationItemData(
    val label: String,
    val destination: NavDestination,
    val icon: ImageVector,
    val testTag: String
)
