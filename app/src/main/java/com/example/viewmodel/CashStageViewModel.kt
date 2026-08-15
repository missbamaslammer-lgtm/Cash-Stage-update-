package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.AudioEngine
import com.example.audio.RhymeAssistant
import com.example.data.local.AppDatabase
import com.example.data.repository.CashStageRepository
import com.example.model.BattleChatMessage
import com.example.model.BattleItem
import com.example.model.CollabProject
import com.example.model.CrewItem
import com.example.model.CsbTransaction
import com.example.model.FxSettings
import com.example.model.StudioTrack
import com.example.model.TrendingDrop
import com.example.model.UserProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.random.Random

enum class NavDestination {
    HOME,
    BATTLES,
    STUDIO,
    COLLAB,
    WALLET,
    PROFILE,
    CREWS,
    CHAT
}

class CashStageViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: CashStageRepository
    val audioEngine: AudioEngine = AudioEngine(application.applicationContext)

    init {
        val db = AppDatabase.getDatabase(application)
        repository = CashStageRepository(db.cashStageDao())
    }

    // Navigation State
    private val _currentDestination = MutableStateFlow(NavDestination.HOME)
    val currentDestination: StateFlow<NavDestination> = _currentDestination.asStateFlow()

    fun navigateTo(dest: NavDestination) {
        _currentDestination.value = dest
    }

    // User Profile
    private val _userProfile = MutableStateFlow(UserProfile())
    val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

    // Room Flows
    val studioTracks: StateFlow<List<StudioTrack>> = repository.allTracks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val battles: StateFlow<List<BattleItem>> = repository.allBattles
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val collabs: StateFlow<List<CollabProject>> = repository.allCollabs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val transactions: StateFlow<List<CsbTransaction>> = repository.allTransactions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val crews: StateFlow<List<CrewItem>> = repository.allCrews
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val trendingDrops: StateFlow<List<TrendingDrop>> = repository.allTrendingDrops
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Artist Vault & Library
    val allVaultTracks: StateFlow<List<com.example.model.ArtistVaultTrack>> = repository.allVaultTracks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val publishedTracks: StateFlow<List<com.example.model.ArtistVaultTrack>> = repository.publishedTracks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val unpublishedTracks: StateFlow<List<com.example.model.ArtistVaultTrack>> = repository.unpublishedTracks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Listen Sessions & Radio
    val listenSessions: StateFlow<List<com.example.model.ListenSessionItem>> = repository.allListenSessions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val radioShows: StateFlow<List<com.example.model.RadioDjShowItem>> = repository.allRadioShows
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Battle Rules & Configuration Toggles
    private val _battleRuleSettings = MutableStateFlow(com.example.model.BattleRuleSettings())
    val battleRuleSettings: StateFlow<com.example.model.BattleRuleSettings> = _battleRuleSettings.asStateFlow()

    fun updateBattleRuleSettings(transform: (com.example.model.BattleRuleSettings) -> com.example.model.BattleRuleSettings) {
        _battleRuleSettings.value = transform(_battleRuleSettings.value)
    }

    fun toggleAnonymousVoting() {
        _battleRuleSettings.value = _battleRuleSettings.value.copy(
            anonymousVoting = !_battleRuleSettings.value.anonymousVoting
        )
    }

    fun toggleCrewInvites() {
        _battleRuleSettings.value = _battleRuleSettings.value.copy(
            crewInvitesEnabled = !_battleRuleSettings.value.crewInvitesEnabled
        )
    }

    fun toggleVideoLiveBattles() {
        _battleRuleSettings.value = _battleRuleSettings.value.copy(
            videoLiveBattlesEnabled = !_battleRuleSettings.value.videoLiveBattlesEnabled
        )
    }

    fun toggleAudioBattlesLive() {
        _battleRuleSettings.value = _battleRuleSettings.value.copy(
            audioBattlesLiveEnabled = !_battleRuleSettings.value.audioBattlesLiveEnabled
        )
    }

    fun toggleAllOtherBattles() {
        _battleRuleSettings.value = _battleRuleSettings.value.copy(
            allOtherBattlesEnabled = !_battleRuleSettings.value.allOtherBattlesEnabled
        )
    }

    fun toggleCrew35sSpitRelay() {
        _battleRuleSettings.value = _battleRuleSettings.value.copy(
            crew35sSpitRelayEnabled = !_battleRuleSettings.value.crew35sSpitRelayEnabled
        )
    }

    // 35 Seconds Crew Spit Relay State
    private val _crewSpitTimer = MutableStateFlow(35)
    val crewSpitTimer: StateFlow<Int> = _crewSpitTimer.asStateFlow()

    private val _isCrewSpitTimerActive = MutableStateFlow(false)
    val isCrewSpitTimerActive: StateFlow<Boolean> = _isCrewSpitTimerActive.asStateFlow()

    private val _activeCrewSpitter = MutableStateFlow("Miss Bama Slammer (Verse Lead)")
    val activeCrewSpitter: StateFlow<String> = _activeCrewSpitter.asStateFlow()

    private var crewSpitJob: kotlinx.coroutines.Job? = null

    fun startCrewSpitTimer() {
        crewSpitJob?.cancel()
        _isCrewSpitTimerActive.value = true
        _crewSpitTimer.value = 35
        audioEngine.playSoundEffect("BELL")
        crewSpitJob = viewModelScope.launch {
            while (_crewSpitTimer.value > 0 && _isCrewSpitTimerActive.value) {
                kotlinx.coroutines.delay(1000)
                _crewSpitTimer.value -= 1
            }
            if (_isCrewSpitTimerActive.value) {
                audioEngine.playSoundEffect("AIRHORN")
                nextCrewSpitter()
            }
        }
    }

    fun pauseCrewSpitTimer() {
        _isCrewSpitTimerActive.value = false
        crewSpitJob?.cancel()
    }

    fun resetCrewSpitTimer() {
        pauseCrewSpitTimer()
        _crewSpitTimer.value = 35
    }

    fun nextCrewSpitter() {
        val spitters = listOf(
            "Miss Bama Slammer (Verse Lead)",
            "Young 808 (Crew Hook Master)",
            "Shadow Spitter (Bridge Hype)",
            "K-Vortex (Rapid Fire Outro)"
        )
        val currentIndex = spitters.indexOf(_activeCrewSpitter.value)
        val nextIndex = (currentIndex + 1) % spitters.size
        _activeCrewSpitter.value = spitters[nextIndex]
        startCrewSpitTimer()
    }

    // Camera Filters & AR Overlays
    val cameraFilters = listOf(
        com.example.model.CameraFilterItem(
            id = "filter_none",
            name = "Raw HD Video",
            category = com.example.model.CameraFilterCategory.ALL,
            emoji = "📹",
            visualDescription = "Clean studio high definition feed without AR filters",
            previewColor = 0xFFFFFFFF
        ),
        // Makeup
        com.example.model.CameraFilterItem(
            id = "makeup_glow",
            name = "Radiant Trap Glow",
            category = com.example.model.CameraFilterCategory.MAKEUP,
            emoji = "✨",
            visualDescription = "Golden skin smoothing, soft studio highlight & blush",
            previewColor = 0xFFFFD700
        ),
        com.example.model.CameraFilterItem(
            id = "makeup_contour",
            name = "Smokey Stage Contour",
            category = com.example.model.CameraFilterCategory.MAKEUP,
            emoji = "💄",
            visualDescription = "Chiseled jawline contour with matte velvet finish",
            previewColor = 0xFFFF69B4
        ),
        // Hats
        com.example.model.CameraFilterItem(
            id = "hat_crown",
            name = "24K Platinum Crown",
            category = com.example.model.CameraFilterCategory.HATS,
            emoji = "👑",
            visualDescription = "Floating 24-karat gold crown with diamond studs",
            previewColor = 0xFFFFD700
        ),
        com.example.model.CameraFilterItem(
            id = "hat_snapback",
            name = "Slammer Gold Snapback",
            category = com.example.model.CameraFilterCategory.HATS,
            emoji = "🧢",
            visualDescription = "Classic sideways street snapback with 3D embroidery",
            previewColor = 0xFF00E5FF
        ),
        com.example.model.CameraFilterItem(
            id = "hat_fedora",
            name = "Diamond Fedora",
            category = com.example.model.CameraFilterCategory.HATS,
            emoji = "🎩",
            visualDescription = "Icy diamond brimmed fedora with shadow glare",
            previewColor = 0xFFCCCCCC
        ),
        // Black Mask
        com.example.model.CameraFilterItem(
            id = "mask_balaclava",
            name = "Tactical Black Balaclava",
            category = com.example.model.CameraFilterCategory.BLACK_MASK,
            emoji = "🥷",
            visualDescription = "Stealth matte black ski mask covering nose & mouth",
            previewColor = 0xFF222222
        ),
        com.example.model.CameraFilterItem(
            id = "mask_cyber",
            name = "Carbon Fiber Face Shield",
            category = com.example.model.CameraFilterCategory.BLACK_MASK,
            emoji = "🎭",
            visualDescription = "Futuristic black carbon fiber respirator with neon HUD",
            previewColor = 0xFF00FF66
        ),
        // Designer Shirt
        com.example.model.CameraFilterItem(
            id = "shirt_monogram",
            name = "Gold Silk Monogram",
            category = com.example.model.CameraFilterCategory.DESIGNER_SHIRT,
            emoji = "👔",
            visualDescription = "Italian luxury monogram silk button-down drape",
            previewColor = 0xFFFFD700
        ),
        com.example.model.CameraFilterItem(
            id = "shirt_leather",
            name = "Cyberpunk Spiked Leather",
            category = com.example.model.CameraFilterCategory.DESIGNER_SHIRT,
            emoji = "🧥",
            visualDescription = "Biker black leather jacket with chrome shoulder spikes",
            previewColor = 0xFFFF3366
        ),
        // Detail
        com.example.model.CameraFilterItem(
            id = "detail_4k",
            name = "4K Cinema Detail & Sharpness",
            category = com.example.model.CameraFilterCategory.DETAIL,
            emoji = "🔍",
            visualDescription = "Micro-contrast boost, edge definition & studio lighting",
            previewColor = 0xFF00E5FF
        ),
        com.example.model.CameraFilterItem(
            id = "detail_neon",
            name = "Neon Cyber Edge Glow",
            category = com.example.model.CameraFilterCategory.DETAIL,
            emoji = "⚡",
            visualDescription = "Luminescent green and cyan silhouette edge lighting",
            previewColor = 0xFF00FF66
        ),
        // Dental
        com.example.model.CameraFilterItem(
            id = "dental_gold_grillz",
            name = "24K Solid Gold Grillz",
            category = com.example.model.CameraFilterCategory.DENTAL,
            emoji = "🦷",
            visualDescription = "Top & bottom row mirror-finish 24-karat gold grillz",
            previewColor = 0xFFFFD700
        ),
        com.example.model.CameraFilterItem(
            id = "dental_diamond_fangs",
            name = "Icy VVS Diamond Fangs",
            category = com.example.model.CameraFilterCategory.DENTAL,
            emoji = "💎",
            visualDescription = "Shimmering baguette diamond encrusted canine fangs",
            previewColor = 0xFFE0FFFF
        ),
        // Eyelashes
        com.example.model.CameraFilterItem(
            id = "lashes_dramatic",
            name = "Dramatic 3D Mink Lashes",
            category = com.example.model.CameraFilterCategory.EYELASHES,
            emoji = "👁️",
            visualDescription = "High-volume winged lashes with flutter shimmer effect",
            previewColor = 0xFFFF69B4
        )
    )

    private val _selectedCameraFilter = MutableStateFlow<com.example.model.CameraFilterItem?>(null)
    val selectedCameraFilter: StateFlow<com.example.model.CameraFilterItem?> = _selectedCameraFilter.asStateFlow()

    fun selectCameraFilter(filter: com.example.model.CameraFilterItem?) {
        _selectedCameraFilter.value = filter
        if (filter != null) {
            audioEngine.playSoundEffect("BOOM")
        }
    }

    private val _isVideoFaceTimeLiveActive = MutableStateFlow(false)
    val isVideoFaceTimeLiveActive: StateFlow<Boolean> = _isVideoFaceTimeLiveActive.asStateFlow()

    fun toggleVideoFaceTimeLive(active: Boolean) {
        _isVideoFaceTimeLiveActive.value = active
    }

    // Artist Vault Actions
    fun toggleTrackPublished(track: com.example.model.ArtistVaultTrack) {
        viewModelScope.launch {
            val newStatus = !track.isPublished
            repository.setTrackPublishedStatus(track.id, newStatus)
            audioEngine.playSoundEffect(if (newStatus) "AIRHORN" else "BELL")
            val action = if (newStatus) "Published to Cash Stage Arena" else "Moved to Private Vault"
            addCsbTransaction(
                title = "Library Status Updated",
                description = "'${track.title}' $action",
                amount = if (newStatus) 50 else 0,
                type = "COLLAB_ROYALTY"
            )
        }
    }

    fun deleteVaultTrack(track: com.example.model.ArtistVaultTrack) {
        viewModelScope.launch {
            repository.deleteVaultTrack(track)
        }
    }

    fun createNewVaultTrack(
        title: String,
        genre: String,
        bpm: Int,
        isPublished: Boolean,
        notes: String
    ) {
        viewModelScope.launch {
            repository.insertVaultTrack(
                com.example.model.ArtistVaultTrack(
                    artistName = _userProfile.value.stageName,
                    title = title,
                    genre = genre,
                    bpm = bpm,
                    isPublished = isPublished,
                    notes = notes
                )
            )
            audioEngine.playSoundEffect("BELL")
        }
    }

    // L4L and Radio Actions
    fun completeL4LSession(session: com.example.model.ListenSessionItem, rating: Int, feedback: String) {
        viewModelScope.launch {
            val updated = session.copy(hasReviewed = true, listenersCount = session.listenersCount + 1)
            repository.updateListenSession(updated)
            audioEngine.playSoundEffect("CHEERING")
            addCsbTransaction(
                title = "Listen 4 Listen Reward",
                description = "Earned +${session.rewardCsb} CSB for detailed peer review on '${session.trackTitle}'",
                amount = session.rewardCsb,
                type = "BATTLE_WIN"
            )
        }
    }

    fun toggleRadioRsvp(show: com.example.model.RadioDjShowItem) {
        viewModelScope.launch {
            repository.toggleRadioRsvp(show.id)
            audioEngine.playSoundEffect("AIRHORN")
        }
    }

    // Active Battle Arena
    private val _selectedBattle = MutableStateFlow<BattleItem?>(null)
    val selectedBattle: StateFlow<BattleItem?> = _selectedBattle.asStateFlow()

    private val _selectedVerse = MutableStateFlow("A") // "A" or "B"
    val selectedVerse: StateFlow<String> = _selectedVerse.asStateFlow()

    private val _activeBattleChats = MutableStateFlow<List<BattleChatMessage>>(emptyList())
    val activeBattleChats: StateFlow<List<BattleChatMessage>> = _activeBattleChats.asStateFlow()

    fun selectBattle(battle: BattleItem) {
        _selectedBattle.value = battle
        _selectedVerse.value = "A"
        viewModelScope.launch {
            repository.getBattleChats(battle.id).collect {
                _activeBattleChats.value = it
            }
        }
    }

    fun closeBattleDetail() {
        _selectedBattle.value = null
    }

    fun selectVerse(verse: String) {
        _selectedVerse.value = verse
        audioEngine.playSoundEffect("808_BOOM")
    }

    fun castBattleVote(battleId: Long, artistChoice: String) {
        viewModelScope.launch {
            val success = repository.voteForArtist(battleId, artistChoice)
            if (success) {
                audioEngine.playSoundEffect("AIRHORN")
                // Update selected battle state if active
                val current = _selectedBattle.value
                if (current != null && current.id == battleId) {
                    _selectedBattle.value = if (artistChoice == "A") {
                        current.copy(artistAVotes = current.artistAVotes + 1, userVotedArtist = "A")
                    } else {
                        current.copy(artistBVotes = current.artistBVotes + 1, userVotedArtist = "B")
                    }
                }
                // Reward human judge with 10 CSB
                addCsbTransaction(
                    title = "Battle Judge Reward",
                    description = "Earned 10 CSB for verified human vote on Battle #$battleId",
                    amount = 10,
                    type = "BATTLE_WIN"
                )
            }
        }
    }

    fun sendBattleChatMessage(battleId: Long, text: String, isTip: Boolean = false, tipAmount: Int = 0) {
        if (text.isBlank()) return
        val profile = _userProfile.value
        val msg = BattleChatMessage(
            battleId = battleId,
            senderName = profile.username,
            senderBadge = "VIP",
            text = text,
            isTip = isTip,
            tipAmount = tipAmount
        )
        viewModelScope.launch {
            repository.sendBattleChat(msg)
            if (isTip && tipAmount > 0) {
                audioEngine.playSoundEffect("CROWD_CHEER")
                addCsbTransaction(
                    title = "Battle Arena Tip Dropped",
                    description = "Tipped $tipAmount CSB in live battle cipher",
                    amount = -tipAmount,
                    type = "TIP_RECEIVED"
                )
            }
        }
    }

    fun createBattle(title: String, beatName: String, bpm: Int, feeCsb: Int, isAnonymous: Boolean, verseText: String) {
        val profile = _userProfile.value
        val newBattle = BattleItem(
            title = title,
            beatName = beatName,
            bpm = bpm,
            entryFeeCsb = feeCsb,
            prizePoolCsb = (feeCsb * 1.8f).toInt(),
            artistAName = if (isAnonymous) "Masked MC #${Random.nextInt(10, 99)}" else profile.username,
            artistAAvatar = if (isAnonymous) "🎭" else "👑",
            artistAVerse = verseText.ifBlank { "Stepped in the booth with no hesitation,\nCash Stage ready for pure domination!" },
            artistAVotes = 1,
            artistBName = "Open Challenger",
            artistBAvatar = "⚔️",
            artistBVerse = "[Waiting for challenger verse upload...]",
            artistBVotes = 0,
            isAnonymous = isAnonymous,
            status = "LIVE",
            timeRemainingSeconds = 3600,
            totalSpectators = 120
        )
        viewModelScope.launch {
            repository.insertBattle(newBattle)
            addCsbTransaction(
                title = "Battle Arena Entry Fee",
                description = "Registered arena battle: $title",
                amount = -feeCsb,
                type = "ENTRY_FEE"
            )
            audioEngine.playSoundEffect("GUN_COCK")
        }
    }

    // Studio & DAW State
    private val _bpm = MutableStateFlow(140)
    val bpm: StateFlow<Int> = _bpm.asStateFlow()

    private val _isMetronomeOn = MutableStateFlow(false)
    val isMetronomeOn: StateFlow<Boolean> = _isMetronomeOn.asStateFlow()

    private val _masterVolume = MutableStateFlow(0.9f)
    val masterVolume: StateFlow<Float> = _masterVolume.asStateFlow()

    private val _fxSettings = MutableStateFlow(FxSettings())
    val fxSettings: StateFlow<FxSettings> = _fxSettings.asStateFlow()

    private val _lyricsPadText = MutableStateFlow(
        "Walk into the cipher, leave the stage in pure combustion,\n" +
        "Drop forty bars of thunder, ain't no room for interruptions!\n" +
        "Stacking CSB high while you scrambling for the beat,\n" +
        "Alabama in the building, never taking a defeat!"
    )
    val lyricsPadText: StateFlow<String> = _lyricsPadText.asStateFlow()

    private val _rhymeSuggestions = MutableStateFlow<List<String>>(emptyList())
    val rhymeSuggestions: StateFlow<List<String>> = _rhymeSuggestions.asStateFlow()

    private val _isFxRackOpen = MutableStateFlow(false)
    val isFxRackOpen: StateFlow<Boolean> = _isFxRackOpen.asStateFlow()

    private val _isRecordingBoothOpen = MutableStateFlow(false)
    val isRecordingBoothOpen: StateFlow<Boolean> = _isRecordingBoothOpen.asStateFlow()

    private val _isExportSuccess = MutableStateFlow<String?>(null)
    val isExportSuccess: StateFlow<String?> = _isExportSuccess.asStateFlow()

    fun updateBpm(newBpm: Int) {
        val clamped = newBpm.coerceIn(60, 200)
        _bpm.value = clamped
        audioEngine.setBpm(clamped)
    }

    fun toggleMetronome() {
        val next = !_isMetronomeOn.value
        _isMetronomeOn.value = next
        audioEngine.setMetronome(next)
    }

    fun setMasterVolume(vol: Float) {
        _masterVolume.value = vol.coerceIn(0f, 1f)
    }

    fun toggleTrackMute(track: StudioTrack) {
        viewModelScope.launch {
            repository.updateTrack(track.copy(isMuted = !track.isMuted))
        }
    }

    fun toggleTrackSolo(track: StudioTrack) {
        viewModelScope.launch {
            repository.updateTrack(track.copy(isSolo = !track.isSolo))
        }
    }

    fun updateTrackVolume(track: StudioTrack, newVolume: Float) {
        viewModelScope.launch {
            repository.updateTrack(track.copy(volume = newVolume.coerceIn(0f, 1f)))
        }
    }

    fun addTrack(type: String = "MAIN_VOCAL") {
        val count = studioTracks.value.size
        if (count >= 30) return // Up to 30 tracks supported
        val typeLabel = when (type) {
            "BEAT" -> "Beat Track ${count + 1}"
            "MAIN_VOCAL" -> "Lead Vocal ${count + 1}"
            "AD_LIB" -> "Ad-Lib Stems ${count + 1}"
            "BACKING_VOCAL" -> "Backing Harmony ${count + 1}"
            else -> "FX Stems ${count + 1}"
        }
        val newTrack = StudioTrack(
            name = typeLabel,
            type = type,
            volume = 0.8f,
            waveformData = "10,30,50,40,70,80,60,40,65,75,55,30,60,50,30,65,50,60,35,50",
            hasRecording = true
        )
        viewModelScope.launch {
            repository.insertTrack(newTrack)
            audioEngine.playSoundEffect("AIRHORN")
        }
    }

    fun duplicateTrack(track: StudioTrack) {
        val count = studioTracks.value.size
        if (count >= 30) return
        val copy = track.copy(id = 0, name = "${track.name} (Copy)")
        viewModelScope.launch {
            repository.insertTrack(copy)
        }
    }

    fun deleteTrack(id: Long) {
        viewModelScope.launch {
            repository.deleteTrack(id)
        }
    }

    fun setFxRackOpen(isOpen: Boolean) {
        _isFxRackOpen.value = isOpen
    }

    fun updateFxSettings(update: (FxSettings) -> FxSettings) {
        _fxSettings.value = update(_fxSettings.value)
    }

    fun applyFxPreset(presetName: String) {
        val preset = when (presetName) {
            "Trap Heat" -> FxSettings(
                eqBass = 0.8f, eqMid = 0.4f, eqTreble = 0.7f,
                compressorThreshold = 0.7f, compressorRatio = 0.5f,
                reverbMix = 0.4f, delayTime = 0.3f, hardTuneEnabled = true,
                hardTuneKey = "C Minor", hardTuneSpeed = 0.95f, activePreset = "Trap Heat"
            )
            "Clean Polish" -> FxSettings(
                eqBass = 0.5f, eqMid = 0.6f, eqTreble = 0.65f,
                compressorThreshold = 0.5f, compressorRatio = 0.3f,
                reverbMix = 0.2f, delayTime = 0.15f, hardTuneEnabled = false,
                hardTuneKey = "A Minor", hardTuneSpeed = 0.4f, activePreset = "Clean Polish"
            )
            "Underground Grit" -> FxSettings(
                eqBass = 0.65f, eqMid = 0.75f, eqTreble = 0.45f,
                compressorThreshold = 0.8f, compressorRatio = 0.7f,
                reverbMix = 0.3f, delayTime = 0.2f, hardTuneEnabled = false,
                hardTuneKey = "D Minor", hardTuneSpeed = 0.1f, activePreset = "Underground Grit"
            )
            "T-Pain Snap" -> FxSettings(
                eqBass = 0.6f, eqMid = 0.5f, eqTreble = 0.8f,
                compressorThreshold = 0.85f, compressorRatio = 0.6f,
                reverbMix = 0.45f, delayTime = 0.35f, hardTuneEnabled = true,
                hardTuneKey = "F# Minor", hardTuneSpeed = 1.0f, activePreset = "T-Pain Snap"
            )
            else -> FxSettings()
        }
        _fxSettings.value = preset
        audioEngine.playSoundEffect("AIRHORN")
    }

    fun updateLyrics(newText: String) {
        _lyricsPadText.value = newText
        // Check rhymes for last word
        val lastWord = newText.trim().split(Regex("\\s+")).lastOrNull() ?: ""
        if (lastWord.length >= 2) {
            _rhymeSuggestions.value = RhymeAssistant.findRhymes(lastWord)
        }
    }

    fun insertRhymeIntoLyrics(rhymeWord: String) {
        _lyricsPadText.value = "${_lyricsPadText.value} $rhymeWord\n"
        val lastWord = rhymeWord.trim()
        _rhymeSuggestions.value = RhymeAssistant.findRhymes(lastWord)
    }

    fun addRandomPunchline() {
        val punch = RhymeAssistant.getRandomPunchline()
        _lyricsPadText.value = "${_lyricsPadText.value}\n$punch"
    }

    fun setRecordingBoothOpen(isOpen: Boolean) {
        _isRecordingBoothOpen.value = isOpen
    }

    fun saveRecordedTake(targetTrackId: Long) {
        val result = audioEngine.stopRecording()
        val waveString = result.sampledWaveform.joinToString(",")
        viewModelScope.launch {
            val track = studioTracks.value.find { it.id == targetTrackId }
            if (track != null) {
                repository.updateTrack(track.copy(
                    waveformData = waveString,
                    hasRecording = true,
                    audioUri = result.filePath
                ))
            } else {
                repository.insertTrack(
                    StudioTrack(
                        name = "Recorded Vocal Take",
                        type = "MAIN_VOCAL",
                        volume = 0.9f,
                        waveformData = waveString,
                        hasRecording = true,
                        audioUri = result.filePath
                    )
                )
            }
            audioEngine.playSoundEffect("CROWD_CHEER")
            _isRecordingBoothOpen.value = false
        }
    }

    fun playTrackAudio(audioUri: String?) {
        audioEngine.playRecordedAudio(audioUri)
    }

    fun exportStudioProject() {
        viewModelScope.launch {
            audioEngine.playSoundEffect("REWIND")
            val title = "Master_Drop_${System.currentTimeMillis() % 10000}.wav"
            _isExportSuccess.value = "Project rendered & mastered successfully! Exported as $title (44.1kHz 24-bit WAV Stereo)"
            addCsbTransaction(
                title = "Studio Render Exported",
                description = "Master export completed: $title",
                amount = 25,
                type = "COLLAB_ROYALTY"
            )
        }
    }

    fun clearExportMessage() {
        _isExportSuccess.value = null
    }

    // Collabs
    fun createCollab(title: String, genre: String, bpm: Int, roles: String, splitA: Int, splitB: Int, splitC: Int, isPrivate: Boolean, desc: String) {
        val profile = _userProfile.value
        val collab = CollabProject(
            title = title,
            genre = genre,
            bpm = bpm,
            creatorName = profile.username,
            creatorAvatar = "👑",
            description = desc,
            openRoles = roles,
            contributorsCount = 1,
            maxContributors = if (splitC > 0) 3 else 2,
            splitA = splitA,
            splitB = splitB,
            splitC = splitC,
            isPrivate = isPrivate,
            status = "OPEN"
        )
        viewModelScope.launch {
            repository.insertCollab(collab)
            audioEngine.playSoundEffect("AIRHORN")
        }
    }

    fun joinCollab(collab: CollabProject) {
        if (collab.contributorsCount >= collab.maxContributors) return
        val updated = collab.copy(
            contributorsCount = collab.contributorsCount + 1,
            stemsUploaded = (collab.stemsUploaded + 1).coerceAtMost(collab.totalStemsRequired),
            status = if (collab.contributorsCount + 1 >= collab.maxContributors) "IN_PROGRESS" else "OPEN"
        )
        viewModelScope.launch {
            repository.updateCollab(updated)
            audioEngine.playSoundEffect("CROWD_CHEER")
            addCsbTransaction(
                title = "Joined Collab Project",
                description = "Contract secured for ${collab.title} (${collab.splitB}% Split)",
                amount = 50,
                type = "COLLAB_ROYALTY"
            )
        }
    }

    // Wallet CSB Operations
    fun addCsbTransaction(title: String, description: String, amount: Int, type: String) {
        val tx = CsbTransaction(
            title = title,
            description = description,
            amountCsb = amount,
            type = type
        )
        viewModelScope.launch {
            repository.addTransaction(tx)
            val updatedBal = (_userProfile.value.csbBalance + amount).coerceAtLeast(0)
            val updatedEarn = if (amount > 0) _userProfile.value.totalEarnings + amount else _userProfile.value.totalEarnings
            _userProfile.value = _userProfile.value.copy(csbBalance = updatedBal, totalEarnings = updatedEarn)
        }
    }

    fun depositCsb(amount: Int, paymentMethod: String) {
        addCsbTransaction(
            title = "CSB Deposit ($paymentMethod)",
            description = "Purchased $amount Cash Stage Bucks via secure checkout",
            amount = amount,
            type = "DEPOSIT"
        )
        audioEngine.playSoundEffect("808_BOOM")
    }

    fun withdrawCsb(amount: Int, payoutAccount: String) {
        if (amount > _userProfile.value.csbBalance) return
        addCsbTransaction(
            title = "CSB Payout Withdrawal ($payoutAccount)",
            description = "Transferred $$amount USD payout directly to account",
            amount = -amount,
            type = "WITHDRAWAL"
        )
        audioEngine.playSoundEffect("REWIND")
    }

    fun boostTrack(drop: TrendingDrop, csbCost: Int = 100) {
        if (_userProfile.value.csbBalance < csbCost) return
        val updated = drop.copy(plays = drop.plays + 2500, tipsCsb = drop.tipsCsb + csbCost)
        viewModelScope.launch {
            repository.updateTrendingDrop(updated)
            addCsbTransaction(
                title = "Track Boost Purchased",
                description = "Boosted '${drop.title}' to Cash Stage Top Billboard",
                amount = -csbCost,
                type = "BOOST"
            )
            audioEngine.playSoundEffect("AIRHORN")
        }
    }

    fun toggleLikeTrendingDrop(drop: TrendingDrop) {
        val updated = drop.copy(
            isLiked = !drop.isLiked,
            likes = if (!drop.isLiked) drop.likes + 1 else drop.likes - 1
        )
        viewModelScope.launch {
            repository.updateTrendingDrop(updated)
        }
    }

    // Roll the Dice random match
    fun rollTheDice(): Pair<String, String> {
        audioEngine.playSoundEffect("GUN_COCK")
        val outcomes = listOf(
            "Battle Arena Matchmaker" to "Paired against MC ShadowSpitter in 140 BPM Drill Cage! Entry: 100 CSB.",
            "Instant Collab Invitation" to "Matched with Producer BeatSmith on an exclusive 808 Trap hook!",
            "High Roller Jackpot Bonus" to "Lucky Roll! Claimed 250 Free CSB spectator bonus in the arena!",
            "Anonymous Cipher Challenge" to "Entered 1-on-1 Blind Lyric Showdown against Masked MC #99!"
        )
        val selected = outcomes.random()
        if (selected.first.contains("Jackpot")) {
            addCsbTransaction(
                title = "Roll The Dice Jackpot",
                description = "Instant CSB bonus from Stage Roll",
                amount = 250,
                type = "BATTLE_WIN"
            )
        }
        return selected
    }

    override fun onCleared() {
        super.onCleared()
        audioEngine.release()
    }
}
