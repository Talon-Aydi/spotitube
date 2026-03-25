package asd.technischleerdoel.spotitube.repository

import asd.technischleerdoel.spotitube.model.Playlist
import org.springframework.data.cassandra.repository.CassandraRepository
import org.springframework.stereotype.Repository

@Repository
interface PlaylistRepository : CassandraRepository<Playlist, String> {
    fun getPlaylistsById(id: Int): MutableList<Playlist>

}