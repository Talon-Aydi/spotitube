package asd.technischleerdoel.spotitube.model

import com.fasterxml.jackson.annotation.JsonProperty

data class LoginRequest(
    @JsonProperty("user") val user: String,
    @JsonProperty("password") val password: String
)