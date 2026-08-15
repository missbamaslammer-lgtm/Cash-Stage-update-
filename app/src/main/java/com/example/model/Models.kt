package com.example.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "studio_tracks")
data class StudioTrack(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val type: String, // "BEAT", "MAIN_VOCAL", "AD_LIB", "BACKING_VOCAL", "FX"
    val volume: Float = 0.8f, // 0.0f to 1.0f
    val isMuted: Boolean = false,
    val isSolo: Boolean = false,
    val pan: Float = 0.0f, // -1.0 (Left) to 1.0 (Right)
    val waveformData: String = "40,65,80,50,90,75,30,60,85,95,70,40,80,60,35,90,65,80,45,70",
    val durationSeconds: Int = 180,
    val hasRecording: Boolean = false,
    val audioUri: String? = null
)

@Entity(tableName = "battles")
data class BattleItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val beatName: String,
    val bpm: Int = 140,
    val entryFeeCsb: Int = 100,
    val prizePoolCsb: Int = 180,
    val artistAName: String,
    val artistAAvatar: String,
    val artistAVerse: String,
    val artistAVotes: Int = 45,
    val artistBName: String,
    val artistBAvatar: String,
    val artistBVerse: String,
    val artistBVotes: Int = 55,
    val isAnonymous: Boolean = false,
    val status: String = "LIVE", // "LIVE", "JUDGING", "FINISHED"
    val timeRemainingSeconds: Int = 3600,
    val userVotedArtist: String? = null, // "A", "B", or null
    val totalSpectators: Int = 1420
)

@Entity(tableName = "collabs")
data class CollabProject(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val genre: String, // "Trap", "Boom Bap", "Drill", "West Coast", "R&B"
    val bpm: Int = 135,
    val creatorName: String,
    val creatorAvatar: String,
    val description: String,
    val openRoles: String, // "Hook, Verse 2, Mixing"
    val contributorsCount: Int = 2,
    val maxContributors: Int = 4,
    val splitA: Int = 50,
    val splitB: Int = 50,
    val splitC: Int = 0,
    val isPrivate: Boolean = false,
    val status: String = "OPEN", // "OPEN", "IN_PROGRESS", "READY_TO_DROP"
    val stemsUploaded: Int = 3,
    val totalStemsRequired: Int = 4
)

@Entity(tableName = "transactions")
data class CsbTransaction(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val amountCsb: Int, // Positive for gain, negative for expense
    val type: String, // "BATTLE_WIN", "TIP_RECEIVED", "COLLAB_ROYALTY", "ENTRY_FEE", "BOOST", "DEPOSIT", "WITHDRAWAL"
    val timestamp: Long = System.currentTimeMillis(),
    val status: String = "COMPLETED"
)

@Entity(tableName = "crews")
data class CrewItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val tag: String,
    val memberCount: Int,
    val rank: Int,
    val battlesWon: Int,
    val totalCsbTreasury: Int,
    val bio: String,
    val leaderName: String = "Miss Bama Slammer",
    val tracksReleased: Int = 24,
    val isUserMember: Boolean = false
)

@Entity(tableName = "trending_drops")
data class TrendingDrop(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val artistName: String,
    val plays: Int,
    val likes: Int,
    val tipsCsb: Int,
    val coverEmoji: String = "🔥",
    val duration: String = "2:45",
    val isLiked: Boolean = false
)

@Entity(tableName = "battle_chats")
data class BattleChatMessage(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val battleId: Long,
    val senderName: String,
    val senderBadge: String? = null,
    val text: String,
    val isTip: Boolean = false,
    val tipAmount: Int = 0,
    val timestamp: Long = System.currentTimeMillis()
)

data class FxSettings(
    val eqBass: Float = 0.5f,
    val eqMid: Float = 0.5f,
    val eqTreble: Float = 0.5f,
    val compressorThreshold: Float = 0.6f,
    val compressorRatio: Float = 0.4f,
    val reverbMix: Float = 0.35f,
    val delayTime: Float = 0.25f,
    val delayFeedback: Float = 0.3f,
    val hardTuneEnabled: Boolean = true,
    val hardTuneKey: String = "C Minor",
    val hardTuneSpeed: Float = 0.9f, // 0 = slow/natural, 1.0 = hard T-Pain snap
    val activePreset: String = "Trap Heat"
)

data class UserProfile(
    val avatar: String = "👑",
    val stageName: String = "Miss Bama Slammer",
    val username: String = "Miss Bama Slammer",
    val handle: String = "@bamaslammer",
    val bioTitle: String = "QUEEN OF THE 808S",
    val bio: String = "Queen of the 808s. Cash Stage Champion. Unmatched flow and heavyweight bars. #SlammerSyndicate",
    val location: String = "Birmingham, AL",
    val isVerified: Boolean = true,
    val plays: Int = 284500,
    val likes: Int = 94200,
    val followers: Int = 38900,
    val fans: Int = 12400,
    val battlesWon: Int = 78,
    val battlesLost: Int = 6,
    val winRate: Int = 93,
    val crewName: String = "Slammer Syndicate",
    val csbBalance: Int = 5450,
    val totalEarnings: Int = 34200
)

@Entity(tableName = "artist_vault_tracks")
data class ArtistVaultTrack(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val artistName: String = "Miss Bama Slammer",
    val title: String,
    val genre: String = "Trap",
    val duration: String = "3:12",
    val plays: Int = 0,
    val bpm: Int = 140,
    val isPublished: Boolean = false, // true = Published, false = Unpublished Vault / Draft
    val waveformData: String = "40,60,80,90,75,60,85,90,70,50,80,95,65,70,85,90,60,40,75,90",
    val audioUri: String? = null,
    val dateAdded: String = "Aug 2026",
    val notes: String = "Master take recorded in Cash Stage DAW"
)

@Entity(tableName = "listen_sessions")
data class ListenSessionItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val artistName: String,
    val artistAvatar: String = "🎧",
    val type: String, // "L4L" (Listen 4 Listen), "LISTEN_NOW_LIVE"
    val trackTitle: String,
    val genre: String,
    val listenersCount: Int = 42,
    val rewardCsb: Int = 25,
    val isQueueActive: Boolean = true,
    val hasReviewed: Boolean = false,
    val liveChatSnippet: String = "Drop your feedback for +25 CSB!"
)

@Entity(tableName = "radio_dj_shows")
data class RadioDjShowItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val showName: String,
    val djName: String,
    val djAvatar: String = "🎛️",
    val timeSlot: String,
    val isLive: Boolean = false,
    val listenersCount: Int = 1240,
    val currentlySpinning: String = "Miss Bama Slammer - Bama Heavyweight (808 Remix)",
    val hasRsvpd: Boolean = false,
    val radioFrequency: String = "98.7 CASH STAGE FM"
)

data class BattleRuleSettings(
    val anonymousVoting: Boolean = true,
    val crewInvitesEnabled: Boolean = true,
    val videoLiveBattlesEnabled: Boolean = true, // FaceTime-style live video
    val audioBattlesLiveEnabled: Boolean = true,
    val allOtherBattlesEnabled: Boolean = true,
    val crew35sSpitRelayEnabled: Boolean = true // Each crew member gets 35 seconds to spit
)

enum class CameraFilterCategory {
    ALL,
    MAKEUP,
    HATS,
    BLACK_MASK,
    DESIGNER_SHIRT,
    DETAIL,
    DENTAL,
    EYELASHES
}

data class CameraFilterItem(
    val id: String,
    val name: String,
    val category: CameraFilterCategory,
    val emoji: String,
    val visualDescription: String,
    val previewColor: Long = 0xFFFFD700
)
