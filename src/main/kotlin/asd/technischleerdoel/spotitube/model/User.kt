package asd.technischleerdoel.spotitube.model

import com.fasterxml.jackson.annotation.JsonProperty
import org.springframework.data.cassandra.core.mapping.Column
import org.springframework.data.cassandra.core.mapping.PrimaryKey
import org.springframework.data.cassandra.core.mapping.Table

@Table("user_by_login")
data class User(
    @Column("username") @PrimaryKey val username: String,
    @Column("full_name") val fullName: String,
    @Column("password") val password: String,
    @Column("user_id") val userId: Int
)



