package asd.technischleerdoel.spotitube.repository

import asd.technischleerdoel.spotitube.model.User
import org.springframework.data.cassandra.repository.CassandraRepository
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : CassandraRepository<User, String> {
    fun findUserByUsername(username: String): MutableList<User>
    fun searchUserByUsername(username: String): MutableList<User>
}