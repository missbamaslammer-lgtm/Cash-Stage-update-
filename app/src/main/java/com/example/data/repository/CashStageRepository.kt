package com.example.data.repository

import com.example.data.local.CashStageDao
import com.example.model.BattleChatMessage
import com.example.model.BattleItem
import com.example.model.CollabProject
import com.example.model.CrewItem
import com.example.model.CsbTransaction
import com.example.model.StudioTrack
import com.example.model.TrendingDrop
import kotlinx.coroutines.flow.Flow

class CashStageRepository(private val dao: CashStageDao) {
    // Tracks
    val allTracks: Flow<List<StudioTrack>> = dao.getAllStudioTracks()
    suspend fun insertTrack(track: StudioTrack) = dao.insertTrack(track)
    suspend fun updateTrack(track: StudioTrack) = dao.updateTrack(track)
    suspend fun deleteTrack(id: Long) = dao.deleteTrack(id)
    suspend fun resetDefaultTracks(tracks: List<StudioTrack>) {
        dao.clearTracks()
        dao.insertTracks(tracks)
    }

    // Battles
    val allBattles: Flow<List<BattleItem>> = dao.getAllBattles()
    fun getBattle(id: Long): Flow<BattleItem?> = dao.getBattleById(id)
    suspend fun insertBattle(battle: BattleItem) = dao.insertBattle(battle)
    suspend fun updateBattle(battle: BattleItem) = dao.updateBattle(battle)
    suspend fun voteForArtist(battleId: Long, choice: String): Boolean {
        val rowsUpdated = if (choice == "A") {
            dao.voteForArtistA(battleId)
        } else {
            dao.voteForArtistB(battleId)
        }
        return rowsUpdated > 0
    }
    suspend fun getBattleDirect(id: Long): BattleItem? = dao.getBattleDirect(id)

    // Collabs
    val allCollabs: Flow<List<CollabProject>> = dao.getAllCollabs()
    suspend fun insertCollab(collab: CollabProject) = dao.insertCollab(collab)
    suspend fun updateCollab(collab: CollabProject) = dao.updateCollab(collab)

    // Transactions
    val allTransactions: Flow<List<CsbTransaction>> = dao.getAllTransactions()
    suspend fun addTransaction(tx: CsbTransaction) = dao.insertTransaction(tx)

    // Crews
    val allCrews: Flow<List<CrewItem>> = dao.getAllCrews()
    suspend fun updateCrew(crew: CrewItem) = dao.updateCrew(crew)

    // Trending
    val allTrendingDrops: Flow<List<TrendingDrop>> = dao.getAllTrendingDrops()
    suspend fun updateTrendingDrop(drop: TrendingDrop) = dao.updateTrendingDrop(drop)

    // Chat
    fun getBattleChats(battleId: Long): Flow<List<BattleChatMessage>> = dao.getBattleChats(battleId)
    suspend fun sendBattleChat(message: BattleChatMessage) = dao.insertBattleChat(message)

    // Artist Vault & Library
    val allVaultTracks: Flow<List<com.example.model.ArtistVaultTrack>> = dao.getAllArtistVaultTracks()
    val publishedTracks: Flow<List<com.example.model.ArtistVaultTrack>> = dao.getPublishedTracks()
    val unpublishedTracks: Flow<List<com.example.model.ArtistVaultTrack>> = dao.getUnpublishedTracks()
    suspend fun insertVaultTrack(track: com.example.model.ArtistVaultTrack) = dao.insertVaultTrack(track)
    suspend fun updateVaultTrack(track: com.example.model.ArtistVaultTrack) = dao.updateVaultTrack(track)
    suspend fun deleteVaultTrack(track: com.example.model.ArtistVaultTrack) = dao.deleteVaultTrack(track)
    suspend fun setTrackPublishedStatus(trackId: Long, isPublished: Boolean) = dao.setTrackPublishedStatus(trackId, isPublished)

    // Listen 4 Listen & Listen Now
    val allListenSessions: Flow<List<com.example.model.ListenSessionItem>> = dao.getAllListenSessions()
    suspend fun updateListenSession(session: com.example.model.ListenSessionItem) = dao.updateListenSession(session)

    // Radio DJ Shows & RSVP
    val allRadioShows: Flow<List<com.example.model.RadioDjShowItem>> = dao.getAllRadioShows()
    suspend fun toggleRadioRsvp(showId: Long) = dao.toggleRadioRsvp(showId)
}
