package asd.technischleerdoel.spotitube.repository

import asd.technischleerdoel.spotitube.model.Token
import org.springframework.data.cassandra.repository.CassandraRepository
import org.springframework.stereotype.Repository


@Repository
interface TokenRepository : CassandraRepository<Token, String>