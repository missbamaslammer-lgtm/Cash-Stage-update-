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
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.CsbTransaction
import com.example.ui.components.SectionHeader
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
import com.example.viewmodel.CashStageViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun WalletScreen(
    viewModel: CashStageViewModel,
    modifier: Modifier = Modifier
) {
    val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()
    val transactions by viewModel.transactions.collectAsStateWithLifecycle()

    var showDepositDialog by remember { mutableStateOf(false) }
    var showWithdrawDialog by remember { mutableStateOf(false) }
    var selectedFilter by remember { mutableStateOf("All Activity") }

    val filteredTx = when (selectedFilter) {
        "Winnings" -> transactions.filter { it.type == "BATTLE_WIN" }
        "Royalties" -> transactions.filter { it.type == "COLLAB_ROYALTY" }
        "Tips" -> transactions.filter { it.type == "TIP_RECEIVED" }
        "Deposits & Payouts" -> transactions.filter { it.type == "DEPOSIT" || it.type == "WITHDRAWAL" }
        else -> transactions
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DarkObsidian),
        contentPadding = PaddingValues(bottom = 90.dp)
    ) {
        // VIP Cash Stage Bucks Gold Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .border(2.dp, Brush.linearGradient(listOf(CashGoldBright, CashGoldDark)), RoundedCornerShape(20.dp))
                    .testTag("csb_vip_card"),
                colors = CardDefaults.cardColors(containerColor = GraphiteCard)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    Color(0xFF2A2210),
                                    Color(0xFF14161F),
                                    Color(0xFF1F1A0D)
                                )
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "CASH STAGE BUCKS",
                                    color = CashGold,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 11.sp,
                                    letterSpacing = 1.5.sp
                                )
                                Text(
                                    text = "VIP ARTIST VAULT",
                                    color = TextSecondary,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Shield,
                                    contentDescription = "Secure",
                                    tint = StudioElectricGreen,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "VERIFIED",
                                    color = StudioElectricGreen,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "AVAILABLE BALANCE",
                            color = TextSecondary,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                text = "${userProfile.csbBalance}",
                                color = CashGoldBright,
                                fontWeight = FontWeight.Black,
                                fontSize = 34.sp
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "CSB",
                                color = CashGold,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                modifier = Modifier.padding(bottom = 4.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "≈ $${userProfile.csbBalance}.00 USD",
                                color = TextMuted,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(bottom = 6.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Stats bar
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(DarkObsidian.copy(alpha = 0.8f))
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text("LIFETIME EARNINGS", color = TextMuted, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                                Text("${userProfile.totalEarnings} CSB", color = CashGold, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                            Column {
                                Text("BATTLES WON", color = TextMuted, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                                Text("${userProfile.battlesWon} Matches", color = BattleRed, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                            Column {
                                Text("ROYALTY SPLIT", color = TextMuted, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                                Text("93% Payout", color = StudioElectricGreen, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }

        // Action Buttons (Deposit, Withdraw)
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { showDepositDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = CashGold, contentColor = Color.Black),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(46.dp)
                        .testTag("deposit_csb_button")
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Deposit", modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("DEPOSIT CSB", fontWeight = FontWeight.Black, fontSize = 12.sp)
                }

                Button(
                    onClick = { showWithdrawDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = GraphiteCard, contentColor = TextPrimary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(46.dp)
                        .border(1.dp, CashGold.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                        .testTag("withdraw_csb_button")
                ) {
                    Icon(imageVector = Icons.Default.ArrowDownward, contentDescription = "Withdraw", tint = CashGold, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("WITHDRAW", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }
        }

        // Compliance & Security Banner
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .clip(RoundedCornerShape(12.dp)),
                color = CharcoalSurface,
                border = androidx.compose.foundation.BorderStroke(1.dp, BorderHighlight.copy(alpha = 0.4f))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Security,
                        contentDescription = "Security",
                        tint = StudioElectricGreen,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Verified Escrow & Token Protection",
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                        Text(
                            text = "Battle entry fees and collab royalties are secured in smart escrow until verified completion.",
                            color = TextSecondary,
                            fontSize = 10.sp
                        )
                    }
                }
            }
        }

        // Transaction History Filter Chips
        item {
            Spacer(modifier = Modifier.height(6.dp))
            SectionHeader(title = "Transaction History Ledger", accentColor = CashGold)
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val filters = listOf("All Activity", "Winnings", "Royalties", "Tips", "Deposits & Payouts")
                items(filters) { filter ->
                    FilterChip(
                        selected = selectedFilter == filter,
                        onClick = { selectedFilter = filter },
                        label = { Text(filter, fontSize = 11.sp) },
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

        // Transaction Items
        items(filteredTx) { tx ->
            val dateFormat = remember { SimpleDateFormat("MMM dd, hh:mm a", Locale.getDefault()) }
            val formattedDate = remember(tx.timestamp) { dateFormat.format(Date(tx.timestamp)) }
            val isPositive = tx.amountCsb > 0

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
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(if (isPositive) StudioElectricGreen.copy(alpha = 0.15f) else BattleRed.copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isPositive) Icons.Default.ArrowUpward else Icons.Default.ArrowDownward,
                                contentDescription = null,
                                tint = if (isPositive) StudioElectricGreen else BattleRed,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Column {
                            Text(
                                text = tx.title,
                                color = TextPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                            Text(
                                text = "${tx.description} • $formattedDate",
                                color = TextSecondary,
                                fontSize = 10.sp
                            )
                        }
                    }

                    Text(
                        text = if (isPositive) "+${tx.amountCsb} CSB" else "${tx.amountCsb} CSB",
                        color = if (isPositive) StudioElectricGreen else BattleRed,
                        fontWeight = FontWeight.Black,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }

    // Deposit CSB Dialog
    if (showDepositDialog) {
        DepositCsbDialog(
            onDismiss = { showDepositDialog = false },
            onDeposit = { amount, method ->
                viewModel.depositCsb(amount, method)
                showDepositDialog = false
            }
        )
    }

    // Withdraw CSB Dialog
    if (showWithdrawDialog) {
        WithdrawCsbDialog(
            maxBalance = userProfile.csbBalance,
            onDismiss = { showWithdrawDialog = false },
            onWithdraw = { amount, account ->
                viewModel.withdrawCsb(amount, account)
                showWithdrawDialog = false
            }
        )
    }
}

@Composable
fun DepositCsbDialog(
    onDismiss: () -> Unit,
    onDeposit: (Int, String) -> Unit
) {
    var selectedAmount by remember { mutableIntStateOf(500) }
    var selectedMethod by remember { mutableStateOf("Google Play In-App") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("Deposit Cash Stage Bucks (CSB)", color = CashGold, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        },
        text = {
            Column {
                Text("Select CSB Package:", color = TextSecondary, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(250 to "$2.50", 500 to "$5.00", 1000 to "$10.00", 2500 to "$25.00").forEach { (amt, price) ->
                        FilterChip(
                            selected = selectedAmount == amt,
                            onClick = { selectedAmount = amt },
                            label = { Text("$amt ($price)", fontSize = 10.sp, fontWeight = FontWeight.Bold) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = CashGold,
                                selectedLabelColor = Color.Black,
                                containerColor = CharcoalSurface,
                                labelColor = TextPrimary
                            ),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text("Payment Method:", color = TextSecondary, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(6.dp))
                listOf("Google Play In-App", "Credit / Debit Card", "Instant Bank Transfer").forEach { method ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (selectedMethod == method) CashGold.copy(alpha = 0.15f) else GraphiteCard)
                            .clickable { selectedMethod = method }
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.Payment, contentDescription = null, tint = CashGold, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(method, color = TextPrimary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onDeposit(selectedAmount, selectedMethod) },
                colors = ButtonDefaults.buttonColors(containerColor = CashGold, contentColor = Color.Black)
            ) {
                Text("CONFIRM DEPOSIT", fontWeight = FontWeight.Bold)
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

@Composable
fun WithdrawCsbDialog(
    maxBalance: Int,
    onDismiss: () -> Unit,
    onWithdraw: (Int, String) -> Unit
) {
    var withdrawAmount by remember { mutableIntStateOf((maxBalance / 2).coerceAtLeast(100)) }
    var payoutAccount by remember { mutableStateOf("Direct Bank Deposit (ACH)") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("Withdraw Cash Stage Bucks", color = CashGold, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        },
        text = {
            Column {
                Text("Available to Withdraw: $maxBalance CSB ($$maxBalance.00 USD)", color = CashGoldBright, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(10.dp))

                Text("Withdraw Amount: $withdrawAmount CSB", color = TextPrimary, fontSize = 12.sp)
                Slider(
                    value = withdrawAmount.toFloat(),
                    onValueChange = { withdrawAmount = it.toInt() },
                    valueRange = 50f..maxBalance.toFloat().coerceAtLeast(50f),
                    colors = SliderDefaults.colors(thumbColor = CashGold, activeTrackColor = CashGold)
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = payoutAccount,
                    onValueChange = { payoutAccount = it },
                    label = { Text("Payout Destination Account", color = TextSecondary) },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CashGold, focusedTextColor = TextPrimary),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onWithdraw(withdrawAmount, payoutAccount) },
                colors = ButtonDefaults.buttonColors(containerColor = StudioElectricGreen, contentColor = Color.Black)
            ) {
                Text("INITIATE PAYOUT", fontWeight = FontWeight.Bold)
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
