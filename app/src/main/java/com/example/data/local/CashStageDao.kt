package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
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
import kotlinx.coroutines.flow.Flow

@Dao
interface CashStageDao {
    // Studio Tracks
    @Query("SELECT * FROM studio_tracks ORDER BY id ASC")
    fun getAllStudioTracks(): Flow<List<StudioTrack>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrack(track: StudioTrack): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTracks(tracks: List<StudioTrack>)

    @Update
    suspend fun updateTrack(track: StudioTrack)

    @Query("DELETE FROM studio_tracks WHERE id = :id")
    suspend fun deleteTrack(id: Long)

    @Query("DELETE FROM studio_tracks")
    suspend fun clearTracks()

    // Battles
    @Query("SELECT * FROM battles ORDER BY id DESC")
    fun getAllBattles(): Flow<List<BattleItem>>

    @Query("SELECT * FROM battles WHERE id = :id")
    fun getBattleById(id: Long): Flow<BattleItem?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBattle(battle: BattleItem): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBattles(battles: List<BattleItem>)

    @Update
    suspend fun updateBattle(battle: BattleItem)

    @Query("UPDATE battles SET artistAVotes = artistAVotes + 1, userVotedArtist = 'A' WHERE id = :battleId AND userVotedArtist IS NULL")
    suspend fun voteForArtistA(battleId: Long): Int

    @Query("UPDATE battles SET artistBVotes = artistBVotes + 1, userVotedArtist = 'B' WHERE id = :battleId AND userVotedArtist IS NULL")
    suspend fun voteForArtistB(battleId: Long): Int

    @Query("SELECT * FROM battles WHERE id = :id LIMIT 1")
    suspend fun getBattleDirect(id: Long): BattleItem?

    // Collabs
    @Query("SELECT * FROM collabs ORDER BY id DESC")
    fun getAllCollabs(): Flow<List<CollabProject>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCollab(collab: CollabProject): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCollabs(collabs: List<CollabProject>)

    @Update
    suspend fun updateCollab(collab: CollabProject)

    // Transactions
    @Query("SELECT * FROM transactions ORDER BY timestamp DESC")
    fun getAllTransactions(): Flow<List<CsbTransaction>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: CsbTransaction): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransactions(transactions: List<CsbTransaction>)

    // Crews
    @Query("SELECT * FROM crews ORDER BY rank ASC")
    fun getAllCrews(): Flow<List<CrewItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCrews(crews: List<CrewItem>)

    @Update
    suspend fun updateCrew(crew: CrewItem)

    // Trending Drops
    @Query("SELECT * FROM trending_drops ORDER BY plays DESC")
    fun getAllTrendingDrops(): Flow<List<TrendingDrop>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrendingDrops(drops: List<TrendingDrop>)

    @Update
    suspend fun updateTrendingDrop(drop: TrendingDrop)

    // Battle Chat
    @Query("SELECT * FROM battle_chats WHERE battleId = :battleId ORDER BY timestamp ASC")
    fun getBattleChats(battleId: Long): Flow<List<BattleChatMessage>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBattleChat(message: BattleChatMessage): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBattleChats(messages: List<BattleChatMessage>)

    // Artist Vault & Library
    @Query("SELECT * FROM artist_vault_tracks ORDER BY id DESC")
    fun getAllArtistVaultTracks(): Flow<List<com.example.model.ArtistVaultTrack>>

    @Query("SELECT * FROM artist_vault_tracks WHERE isPublished = 1 ORDER BY id DESC")
    fun getPublishedTracks(): Flow<List<com.example.model.ArtistVaultTrack>>

    @Query("SELECT * FROM artist_vault_tracks WHERE isPublished = 0 ORDER BY id DESC")
    fun getUnpublishedTracks(): Flow<List<com.example.model.ArtistVaultTrack>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVaultTrack(track: com.example.model.ArtistVaultTrack): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVaultTracks(tracks: List<com.example.model.ArtistVaultTrack>)

    @Update
    suspend fun updateVaultTrack(track: com.example.model.ArtistVaultTrack)

    @Delete
    suspend fun deleteVaultTrack(track: com.example.model.ArtistVaultTrack)

    @Query("UPDATE artist_vault_tracks SET isPublished = :isPublished WHERE id = :trackId")
    suspend fun setTrackPublishedStatus(trackId: Long, isPublished: Boolean)

    // Listen 4 Listen & Listen Now Sessions
    @Query("SELECT * FROM listen_sessions ORDER BY id DESC")
    fun getAllListenSessions(): Flow<List<com.example.model.ListenSessionItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertListenSessions(sessions: List<com.example.model.ListenSessionItem>)

    @Update
    suspend fun updateListenSession(session: com.example.model.ListenSessionItem)

    // Radio DJ Shows & RSVP
    @Query("SELECT * FROM radio_dj_shows ORDER BY isLive DESC, id ASC")
    fun getAllRadioShows(): Flow<List<com.example.model.RadioDjShowItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRadioShows(shows: List<com.example.model.RadioDjShowItem>)

    @Update
    suspend fun updateRadioShow(show: com.example.model.RadioDjShowItem)

    @Query("UPDATE radio_dj_shows SET hasRsvpd = NOT hasRsvpd, listenersCount = CASE WHEN hasRsvpd = 0 THEN listenersCount + 1 ELSE listenersCount - 1 END WHERE id = :showId")
    suspend fun toggleRadioRsvp(showId: Long)
}
