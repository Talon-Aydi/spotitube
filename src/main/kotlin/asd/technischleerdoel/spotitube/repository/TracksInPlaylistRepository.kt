package asd.technischleerdoel.spotitube.repository

import asd.technischleerdoel.spotitube.repository.connection.ConnectionManager
import asd.technischleerdoel.spotitube.model.Track
import asd.technischleerdoel.spotitube.model.TrackResponse
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional

@Repository
class TracksInPlaylistRepository(private val connectionManager: ConnectionManager) {
    fun getTracksFromPlaylist(playlistId: String): TrackResponse {
        val sql = """
        SELECT t.*, tip.offline_available
        FROM Track t
        INNER JOIN Track_In_Playlist tip ON t.track_id = tip.track_id
        WHERE tip.playlist_id = ?
    """
        return try {
            val tracks = connectionManager.jdbcTemplate.query(sql, { rs, _ ->
                Track(
                    id = rs.getInt("track_id"),
                    title = rs.getString("title"),
                    performer = rs.getString("performer"),
                    duration = rs.getInt("duration"),
                    album = rs.getString("album"),
                    playcount = rs.getInt("playcount"),
                    publicationDate = rs.getDate("publication_date"),
                    description = rs.getString("description"),
                    offlineAvailable = rs.getInt("offline_available") == 1,
                )
            }, playlistId)
            TrackResponse(tracks)
        } catch (e: Exception) {
            println("Error fetching tracks for playlist: ${e.message}")
            return TrackResponse(emptyList())
        }
    }

    @Transactional
    fun addTrackToPlaylist(playlistId: String, track: Track): Int {
        val sql = """
        INSERT INTO Track_In_Playlist (track_id, playlist_id, offline_available)
        VALUES (?, ?, ?)
        """
        return try {
            connectionManager.jdbcTemplate.update(sql, track.id, playlistId, track.offlineAvailable)
        } catch (e: NoSuchElementException) {
            println("Error adding tracks to playlist: ${e.message}")
            throw e
        }
    }

    @Transactional
    fun deleteTrackFromPlaylist(playlistId: String, trackId: String): Int {
        val sql = """
        DELETE FROM Track_In_Playlist
        WHERE track_id = ? AND playlist_id = ?
        """
        return try {
            connectionManager.jdbcTemplate.update(sql, trackId, playlistId)
        } catch (e: NoSuchElementException) {
            println("Error deleting tracks from playlist: ${e.message}")
            throw e
        }
    }
}