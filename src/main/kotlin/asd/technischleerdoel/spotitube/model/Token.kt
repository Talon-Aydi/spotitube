package asd.technischleerdoel.spotitube.model

import com.fasterxml.jackson.annotation.JsonIgnore
import com.fasterxml.jackson.annotation.JsonProperty
import org.springframework.data.cassandra.core.mapping.PrimaryKey
import org.springframework.data.cassandra.core.mapping.Table

@Table("token_by_user")
data class Token(
    @JsonIgnore @PrimaryKey("user_id") val user_id: Int,
    @JsonProperty("token") val auth_token: String,
    @JsonProperty("user") val full_name: String
)

