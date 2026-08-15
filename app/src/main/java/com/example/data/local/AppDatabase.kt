package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.model.ArtistVaultTrack
import com.example.model.BattleChatMessage
import com.example.model.BattleItem
import com.example.model.CollabProject
import com.example.model.CrewItem
import com.example.model.CsbTransaction
import com.example.model.ListenSessionItem
import com.example.model.RadioDjShowItem
import com.example.model.StudioTrack
import com.example.model.TrendingDrop
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        StudioTrack::class,
        BattleItem::class,
        CollabProject::class,
        CsbTransaction::class,
        CrewItem::class,
        TrendingDrop::class,
        BattleChatMessage::class,
        ArtistVaultTrack::class,
        ListenSessionItem::class,
        RadioDjShowItem::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun cashStageDao(): CashStageDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "cash_stage_db"
                ).fallbackToDestructiveMigration()
                .addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        CoroutineScope(Dispatchers.IO).launch {
                            INSTANCE?.let { seedInitialData(it.cashStageDao()) }
                        }
                    }
                }).build()
                INSTANCE = instance
                instance
            }
        }

        private suspend fun seedInitialData(dao: CashStageDao) {
            // Seed Initial Multitrack Studio Project
            dao.insertTracks(
                listOf(
                    StudioTrack(
                        name = "Beat - Heavy 808 Drill",
                        type = "BEAT",
                        volume = 0.85f,
                        waveformData = "70,85,95,60,90,100,65,80,95,100,75,85,90,95,70,80,100,85,75,90",
                        hasRecording = true
                    ),
                    StudioTrack(
                        name = "Main Vocal - Lead Verse",
                        type = "MAIN_VOCAL",
                        volume = 0.95f,
                        waveformData = "30,60,85,90,75,40,65,80,95,70,35,80,60,40,90,65,80,45,70,85",
                        hasRecording = true
                    ),
                    StudioTrack(
                        name = "Ad-libs & Chants (Yeah! Cash!)",
                        type = "AD_LIB",
                        volume = 0.70f,
                        waveformData = "0,0,45,0,0,60,0,0,50,0,0,70,0,0,80,0,0,50,0,65",
                        hasRecording = true
                    ),
                    StudioTrack(
                        name = "Backing Vocals - Octave Double",
                        type = "BACKING_VOCAL",
                        volume = 0.60f,
                        waveformData = "20,40,60,70,55,30,50,60,75,50,25,60,45,30,70,50,60,35,50,65",
                        hasRecording = true
                    )
                )
            )

            // Seed Live Battles
            dao.insertBattles(
                listOf(
                    BattleItem(
                        title = "Atlanta 808 Showdown",
                        beatName = "Midnight Mayhem (142 BPM)",
                        bpm = 142,
                        entryFeeCsb = 250,
                        prizePoolCsb = 450,
                        artistAName = "Miss Bama Slammer",
                        artistAAvatar = "👑",
                        artistAVerse = "Walk into the cipher, leave the stage in pure combustion,\nDrop forty bars of thunder, ain't no room for interruptions!\nStacking CSB high while you scrambling for the beat,\nAlabama in the building, never taking a defeat!",
                        artistAVotes = 184,
                        artistBName = "Ghost Cipher",
                        artistBAvatar = "👻",
                        artistBVerse = "Phantoms in the frequency, slicing through the static,\nEvery cadence that I drop is mathematically erratic.\nClaiming you the queen but your crown is made of tin,\nCash Stage arena is the trap you stepped in!",
                        artistBVotes = 129,
                        isAnonymous = false,
                        status = "LIVE",
                        timeRemainingSeconds = 1420,
                        totalSpectators = 3120
                    ),
                    BattleItem(
                        title = "High-Stakes Anonymous Cage",
                        beatName = "Grimy Basement (90 BPM)",
                        bpm = 90,
                        entryFeeCsb = 500,
                        prizePoolCsb = 950,
                        artistAName = "Masked Lyricist #44",
                        artistAAvatar = "🎭",
                        artistAVerse = "No faces, just venom, no clout-chasing names,\nStraight microphone murder, resetting the game.\nTurn the monitors up, let the subwoofer choke,\nOne punchline leaves your whole crew in smoke!",
                        artistAVotes = 310,
                        artistBName = "Shadow Spitter #89",
                        artistBAvatar = "👤",
                        artistBVerse = "Dark alleys, hard kicks, vintage SP-1200,\nRhymes hit so heavy make the pavement rumble.\nPut your CSB up if you think you can flow,\nReferee count to ten, that's a cold KO!",
                        artistBVotes = 295,
                        isAnonymous = true,
                        status = "LIVE",
                        timeRemainingSeconds = 2800,
                        totalSpectators = 5890
                    ),
                    BattleItem(
                        title = "Drill King Invitational",
                        beatName = "London Fog (140 BPM)",
                        bpm = 140,
                        entryFeeCsb = 1000,
                        prizePoolCsb = 1900,
                        artistAName = "K-Vortex",
                        artistAAvatar = "⚡",
                        artistAVerse = "Sliding on the sliding hi-hats, sharp like a katana,\nRun through your whole squad from Harlem to Havana.",
                        artistAVotes = 420,
                        artistBName = "Miss Bama Slammer",
                        artistBAvatar = "👑",
                        artistBVerse = "Slide all you want, but you sliding off a cliff,\nCash Stage belongs to the queen, heavy drift!",
                        artistBVotes = 610,
                        isAnonymous = false,
                        status = "FINISHED",
                        timeRemainingSeconds = 0,
                        userVotedArtist = "B",
                        totalSpectators = 8400
                    )
                )
            )

            // Seed Collab Projects
            dao.insertCollabs(
                listOf(
                    CollabProject(
                        title = "Midnight Platinum (Hook Needed)",
                        genre = "Trap",
                        bpm = 138,
                        creatorName = "Miss Bama Slammer",
                        creatorAvatar = "👑",
                        description = "I laid down 2 heavy verses on a dark melodic piano trap beat. Need a soulful auto-tune melodic hook and backing ad-libs.",
                        openRoles = "Hook, Female Vocalist, Ad-libs",
                        contributorsCount = 2,
                        maxContributors = 3,
                        splitA = 50,
                        splitB = 30,
                        splitC = 20,
                        isPrivate = false,
                        status = "OPEN",
                        stemsUploaded = 2,
                        totalStemsRequired = 4
                    ),
                    CollabProject(
                        title = "East Coast Renaissance",
                        genre = "Boom Bap",
                        bpm = 92,
                        creatorName = "DarcVinyl",
                        creatorAvatar = "🎧",
                        description = "Sample-chopped dusty soul loop. Looking for rapid-fire lyricists to trade 8-bar verses.",
                        openRoles = "Verse 2, Scratch Outro",
                        contributorsCount = 3,
                        maxContributors = 4,
                        splitA = 40,
                        splitB = 30,
                        splitC = 30,
                        isPrivate = false,
                        status = "IN_PROGRESS",
                        stemsUploaded = 3,
                        totalStemsRequired = 4
                    ),
                    CollabProject(
                        title = "Crew Anthem 2026",
                        genre = "Drill",
                        bpm = 144,
                        creatorName = "Slammer Syndicate",
                        creatorAvatar = "🏆",
                        description = "Exclusive crew collaboration for the Cash Stage Worldwide Leaderboard.",
                        openRoles = "Slammer Members Only",
                        contributorsCount = 4,
                        maxContributors = 4,
                        splitA = 25,
                        splitB = 25,
                        splitC = 25,
                        isPrivate = true,
                        status = "READY_TO_DROP",
                        stemsUploaded = 4,
                        totalStemsRequired = 4
                    )
                )
            )

            // Seed Transactions
            dao.insertTransactions(
                listOf(
                    CsbTransaction(
                        title = "Battle Winnings - Atlanta 808 Showdown",
                        description = "1st Place Winner vs Ghost Cipher",
                        amountCsb = 450,
                        type = "BATTLE_WIN",
                        timestamp = System.currentTimeMillis() - 1000 * 60 * 30
                    ),
                    CsbTransaction(
                        title = "Track Royalty - 808 Royalty Solo Drop",
                        description = "Streaming splits & plays payout",
                        amountCsb = 120,
                        type = "COLLAB_ROYALTY",
                        timestamp = System.currentTimeMillis() - 1000 * 60 * 180
                    ),
                    CsbTransaction(
                        title = "Live Tip Received from @TrapGod88",
                        description = "Dropped 50 CSB during live verse playback",
                        amountCsb = 50,
                        type = "TIP_RECEIVED",
                        timestamp = System.currentTimeMillis() - 1000 * 60 * 420
                    ),
                    CsbTransaction(
                        title = "Battle Entry Fee - Drill King Invitational",
                        description = "Tournament registration escrow",
                        amountCsb = -500,
                        type = "ENTRY_FEE",
                        timestamp = System.currentTimeMillis() - 1000 * 60 * 1200
                    ),
                    CsbTransaction(
                        title = "Wallet Deposit (Credit / In-App)",
                        description = "Added 2,000 CSB to player bank",
                        amountCsb = 2000,
                        type = "DEPOSIT",
                        timestamp = System.currentTimeMillis() - 1000 * 60 * 2400
                    )
                )
            )

            // Seed Crews
            dao.insertCrews(
                listOf(
                    CrewItem(
                        name = "Slammer Syndicate",
                        tag = "[SLAM]",
                        memberCount = 24,
                        rank = 1,
                        battlesWon = 342,
                        totalCsbTreasury = 84500,
                        bio = "Founded by Miss Bama Slammer. Undisputed champions of Cash Stage.",
                        isUserMember = true
                    ),
                    CrewItem(
                        name = "808 Dynasty",
                        tag = "[808D]",
                        memberCount = 30,
                        rank = 2,
                        battlesWon = 298,
                        totalCsbTreasury = 62100,
                        bio = "Heavy sub bass and ruthless punchlines.",
                        isUserMember = false
                    ),
                    CrewItem(
                        name = "Cipher Killers",
                        tag = "[CK]",
                        memberCount = 18,
                        rank = 3,
                        battlesWon = 215,
                        totalCsbTreasury = 41200,
                        bio = "Underground lyricists dominating the anonymous cages.",
                        isUserMember = false
                    )
                )
            )

            // Seed Trending Drops
            dao.insertTrendingDrops(
                listOf(
                    TrendingDrop(
                        title = "Bama Heavyweight (Prod. by 808 Mafia)",
                        artistName = "Miss Bama Slammer",
                        plays = 142300,
                        likes = 34200,
                        tipsCsb = 8900,
                        coverEmoji = "👑",
                        duration = "2:52",
                        isLiked = true
                    ),
                    TrendingDrop(
                        title = "Cash Out Or Fold",
                        artistName = "K-Vortex ft. Ghost Cipher",
                        plays = 98400,
                        likes = 18900,
                        tipsCsb = 4300,
                        coverEmoji = "🔥",
                        duration = "3:10",
                        isLiked = false
                    ),
                    TrendingDrop(
                        title = "Street Geometry",
                        artistName = "DarcVinyl",
                        plays = 76100,
                        likes = 12400,
                        tipsCsb = 2100,
                        coverEmoji = "💿",
                        duration = "2:30",
                        isLiked = false
                    )
                )
            )

            // Seed Battle Chat
            dao.insertBattleChats(
                listOf(
                    BattleChatMessage(
                        battleId = 1,
                        senderName = "TrapGod88",
                        senderBadge = "VIP",
                        text = "MISS BAMA SLAMMER JUST TORE THE BOOTH DOWN 🔥🔥🔥",
                        isTip = true,
                        tipAmount = 50,
                        timestamp = System.currentTimeMillis() - 1000 * 60 * 5
                    ),
                    BattleChatMessage(
                        battleId = 1,
                        senderName = "LyricJudge_ATL",
                        senderBadge = "PRO",
                        text = "That 4th bar cadence shift was filthy. Voting Miss Bama.",
                        isTip = false,
                        tipAmount = 0,
                        timestamp = System.currentTimeMillis() - 1000 * 60 * 3
                    ),
                    BattleChatMessage(
                        battleId = 1,
                        senderName = "VocalScout",
                        senderBadge = null,
                        text = "Ghost had crazy multisyllabics though! Close battle!!",
                        isTip = false,
                        tipAmount = 0,
                        timestamp = System.currentTimeMillis() - 1000 * 60 * 1
                    )
                )
            )

            // Seed Artist Library & Vault (Published vs Unpublished)
            dao.insertVaultTracks(
                listOf(
                    ArtistVaultTrack(
                        artistName = "Miss Bama Slammer",
                        title = "Bama Heavyweight (Radio Edit)",
                        genre = "Southern Trap",
                        duration = "2:52",
                        plays = 142300,
                        bpm = 142,
                        isPublished = true,
                        dateAdded = "Aug 10, 2026",
                        notes = "Official Platinum single on Cash Stage Charts"
                    ),
                    ArtistVaultTrack(
                        artistName = "Miss Bama Slammer",
                        title = "Queen of 808s (Live Arena Version)",
                        genre = "Hardcore Hip Hop",
                        duration = "3:15",
                        plays = 89400,
                        bpm = 138,
                        isPublished = true,
                        dateAdded = "Aug 02, 2026",
                        notes = "Mastered stereo bounce with live crowd audio"
                    ),
                    ArtistVaultTrack(
                        artistName = "Miss Bama Slammer",
                        title = "Unreleased 35s Spit Relay Demo #3",
                        genre = "Drill",
                        duration = "1:45",
                        plays = 0,
                        bpm = 144,
                        isPublished = false, // Unpublished Vault / Draft
                        dateAdded = "Aug 14, 2026",
                        notes = "Private crew demo with 35s rapid-fire verse cut"
                    ),
                    ArtistVaultTrack(
                        artistName = "Miss Bama Slammer",
                        title = "Midnight Cypher Stem B - 24K Grillz Take",
                        genre = "Trap",
                        duration = "2:20",
                        plays = 0,
                        bpm = 140,
                        isPublished = false, // Unpublished Vault / Draft
                        dateAdded = "Aug 14, 2026",
                        notes = "Raw vocal stems recorded with hard-tune and reverb"
                    )
                )
            )

            // Seed Listen 4 Listen & Listen Now Sessions
            dao.insertListenSessions(
                listOf(
                    ListenSessionItem(
                        title = "L4L Trap Vault Review Exchange",
                        artistName = "K-Vortex",
                        artistAvatar = "⚡",
                        type = "L4L",
                        trackTitle = "Vortex Flow (Rough Master)",
                        genre = "Trap",
                        listenersCount = 28,
                        rewardCsb = 25,
                        liveChatSnippet = "Review full 45s snippet to earn 25 CSB & unlock instant feedback trade!"
                    ),
                    ListenSessionItem(
                        title = "Boom Bap Lyricists Feedback Room",
                        artistName = "DarcVinyl",
                        artistAvatar = "🎧",
                        type = "L4L",
                        trackTitle = "90s SP-1200 Soul Loop",
                        genre = "Boom Bap",
                        listenersCount = 19,
                        rewardCsb = 25,
                        liveChatSnippet = "Looking for mix feedback on the snare transient and 8-bar flow."
                    ),
                    ListenSessionItem(
                        title = "LIVE UNRELEASED DROP PARTY 🔴",
                        artistName = "Miss Bama Slammer",
                        artistAvatar = "👑",
                        type = "LISTEN_NOW_LIVE",
                        trackTitle = "Slammer Syndicate Heavy Anthem",
                        genre = "Southern Trap",
                        listenersCount = 184,
                        rewardCsb = 50,
                        liveChatSnippet = "Playing live for 180+ active listeners with live tips and reactions!"
                    )
                )
            )

            // Seed Radio Live DJ Shows & RSVP
            dao.insertRadioShows(
                listOf(
                    RadioDjShowItem(
                        showName = "DJ Drama Southern Slams Live Radio",
                        djName = "DJ Drama",
                        djAvatar = "🎛️",
                        timeSlot = "BROADCASTING LIVE 🔴",
                        isLive = true,
                        listenersCount = 3840,
                        currentlySpinning = "Miss Bama Slammer - Bama Heavyweight (Official Master)",
                        hasRsvpd = true,
                        radioFrequency = "104.5 CASH STAGE FM"
                    ),
                    RadioDjShowItem(
                        showName = "Midnight 808s Syndicate Megamix",
                        djName = "DJ Scream & Miss Bama",
                        djAvatar = "🔥",
                        timeSlot = "Tonight @ 10:00 PM CST",
                        isLive = false,
                        listenersCount = 920,
                        currentlySpinning = "Unreleased Crew Battles & Hot Drops",
                        hasRsvpd = false,
                        radioFrequency = "98.7 PIRATE RADIO"
                    ),
                    RadioDjShowItem(
                        showName = "Worldwide Cipher Breakdown & Rap Battles",
                        djName = "DJ Premier Live",
                        djAvatar = "🎧",
                        timeSlot = "Tomorrow @ 8:00 PM EST",
                        isLive = false,
                        listenersCount = 1520,
                        currentlySpinning = "Underground Anonymous Cage Highlights",
                        hasRsvpd = false,
                        radioFrequency = "101.1 CYPHER RADIO"
                    )
                )
            )
        }
    }
}
