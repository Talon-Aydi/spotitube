package asd.technischleerdoel.spotitube.repository

import asd.technischleerdoel.spotitube.repository.connection.ConnectionManager
import asd.technischleerdoel.spotitube.model.Track
import asd.technischleerdoel.spotitube.model.TrackResponse
import org.springframework.stereotype.Repository

@Repository
class TrackRepository(private val connectionManager: ConnectionManager) {

    fun getTracks(playlistId: String): TrackResponse {
        val sql = """
            SELECT t.*
            FROM Track t
            WHERE NOT EXISTS (
                SELECT 1
                FROM Track_In_Playlist tip
                WHERE tip.track_id = t.track_id
                  AND tip.playlist_id = ?
            )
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
            println("Error fetching tracks: ${e.message}")
            return TrackResponse(emptyList())
        }
    }
}