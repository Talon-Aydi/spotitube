package asd.technischleerdoel.spotitube.repository

import asd.technischleerdoel.spotitube.model.Track
import org.springframework.data.cassandra.repository.CassandraRepository
import org.springframework.stereotype.Repository


@Repository
interface TracksInPlaylistRepository : CassandraRepository<Track, String> {

}