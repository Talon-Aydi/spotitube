package asd.technischleerdoel.spotitube.service

import asd.technischleerdoel.spotitube.model.Track
import asd.technischleerdoel.spotitube.repository.TracksInPlaylistRepository
import asd.technischleerdoel.spotitube.model.TrackResponse
import org.springframework.stereotype.Service
import java.util.NoSuchElementException

@Service
class TracksInPlaylistService(private val tracksInPlaylistRepository: TracksInPlaylistRepository) {
    fun getTracksOnPlaylist(playlistId: String): TrackResponse? {
        return null
    }

    fun addTrackToPlaylist(playlistId: String, track: Track) : TrackResponse? {
        return null
    }

    fun deleteTrackFromPlaylist(playlistId: String, trackId: String): TrackResponse? {
        return null
    }
}