package asd.technischleerdoel.spotitube.service

import asd.technischleerdoel.spotitube.model.LoginRequest
import asd.technischleerdoel.spotitube.repository.UserRepository
import asd.technischleerdoel.spotitube.model.Token
import asd.technischleerdoel.spotitube.model.User
import asd.technischleerdoel.spotitube.repository.TokenRepository
import org.springframework.stereotype.Service

@Service
class LoginService(
    private val userRepository: UserRepository,
    private val tokenRepository: TokenRepository
) {

    fun verifyUser(username: String, password: String): Token {
        val dbUser: User = userRepository.findById(username).get()
        print(dbUser)
        if (dbUser.password != password) {
            throw SecurityException("Invalid password")
        }

        return verifyToken(dbUser)
    }

    fun verifyToken(user: User): Token {
        val userId = user.userId.toString()
        return tokenRepository.findById(userId).orElseGet {
            createAndSaveToken(user)
        }
    }
    fun createAndSaveToken(user: User): Token {
        val token = Token(
            user_id = user.userId,
            auth_token = generateToken(),
            full_name = user.fullName
        )

        tokenRepository.save(token)
        return token
    }

    fun generateToken(length: Int = 12): String {
        val allowedChars = ('0'..'9')
        return (1..length)
            .map { allowedChars.random() }
            .chunked(4)
            .joinToString("-") { it.joinToString("") }
    }
}