package asd.technischleerdoel.spotitube.controllers

import asd.technischleerdoel.spotitube.model.TrackResponse
import asd.technischleerdoel.spotitube.service.TrackService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/tracks")
class TrackController(private val trackService: TrackService) {
    @GetMapping
    fun getTracks(@RequestParam("forPlaylist") playlistId: String) : TrackResponse? {
        return trackService.getTracks(playlistId)
    }
}