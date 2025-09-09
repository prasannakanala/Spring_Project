//package com.vilt.saraswati.client;
//
//import java.util.List;
//
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//
//import com.vilt.saraswati.dto.PlayerDto;
//import com.vilt.saraswati.dto.TournamentResponseDTO;
//
//@FeignClient(name = "player-management" )
//public interface PlayerClient {
//
//	@GetMapping("/api/players/{id}")
//    public ResponseEntity<PlayerDto> getPlayer(@PathVariable long id);
//}
//
//
//
//
