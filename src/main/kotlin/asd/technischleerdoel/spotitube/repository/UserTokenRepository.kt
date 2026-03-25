package asd.technischleerdoel.spotitube.repository

import asd.technischleerdoel.spotitube.model.Token
import asd.technischleerdoel.spotitube.repository.connection.ConnectionManager
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional
import java.sql.SQLException

@Repository
class UserTokenRepository(private val connectionManager: ConnectionManager) {
    @Transactional
    fun fetchToken(userId: String): Token? {
        val sql = "SELECT t.token, u.full_name " +
                "FROM Token t " +
                "LEFT JOIN [User] u " +
                "ON t.user_id = u.user_id " +
                "WHERE t.user_id = ?"

        return try {
            val results = connectionManager.jdbcTemplate.query(sql, { rs, _ ->
                Token(
                    user = rs.getString("full_name"),
                    token = rs.getString("token")
                )
            }, userId)

            return results.firstOrNull() ?: createTokenForUser(userId)
        } catch (e: Exception) {
            println("Error fetching token: ${e.message}")
            null
        }
    }

    @Transactional
    fun createTokenForUser(userId: String): Token? {
        val sql = "INSERT INTO Token (user_id, token)  VALUES (?, ?)"
        return try {
            connectionManager.jdbcTemplate.update(sql,userId, generateToken())
            fetchToken(userId)
        } catch (e: SQLException) {
            println("Error adding token to DB: ${e.message}")
            throw e
        }
    }

    fun generateToken(length: Int = 12): String {
        val allowedChars = ('0'..'9')
        return (1..length)
            .map { allowedChars.random() }
            .chunked(4)
            .joinToString("-") { it.joinToString("") }
    }
}