package asd.technischleerdoel.spotitube.repository

import asd.technischleerdoel.spotitube.repository.connection.ConnectionManager
import asd.technischleerdoel.spotitube.model.Token
import org.springframework.dao.EmptyResultDataAccessException
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional

@Repository
class UserRepository(private val connectionManager: ConnectionManager, private val userTokenRepository: UserTokenRepository) {
    @Transactional
    fun findByUsername(username: String, password: String): Token? {
                val sql = "SELECT user_id, full_name\n" +
                "FROM [User] \n" +
                "WHERE username = ? AND password = ?"
        return try {
            connectionManager.jdbcTemplate.queryForObject(sql, { rs, _ ->
                userTokenRepository.fetchToken(rs.getString("user_id"))
            }, username, password)
        } catch (e: Exception) {
            println("Error fetching user: ${e.message}")
            null
        }
    }
}