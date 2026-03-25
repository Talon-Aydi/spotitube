package asd.technischleerdoel.spotitube.service

import asd.technischleerdoel.spotitube.repository.PlaylistRepository
import asd.technischleerdoel.spotitube.model.Playlist
import asd.technischleerdoel.spotitube.model.PlaylistResponse
import org.springframework.stereotype.Service
import java.util.NoSuchElementException

@Service
class PlaylistService(private val playlistRepository: PlaylistRepository) {
    fun getPlaylists(token: String): PlaylistResponse? {
        return null
    }

    fun deletePlaylist(id: String, token: String) : PlaylistResponse? {
        return null
    }

    fun addPlaylist(playlist: Playlist, token: String) : PlaylistResponse? {
        return null
    }

    fun editPlaylist(playlist: Playlist, token: String) : PlaylistResponse? {
        return null
    }
}