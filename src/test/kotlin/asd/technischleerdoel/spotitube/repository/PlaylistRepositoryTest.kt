package asd.technischleerdoel.spotitube.repository
import asd.technischleerdoel.spotitube.repository.connection.ConnectionManager
import io.mockk.every
import io.mockk.mockk
import org.springframework.jdbc.core.JdbcTemplate

class PlaylistRepositoryTest {
    private val mockJdbcTemplate: JdbcTemplate = mockk()
    private val connectionManager: ConnectionManager = mockk {
        every { jdbcTemplate } returns mockJdbcTemplate
    }
    private val repository = PlaylistRepository(connectionManager)
}