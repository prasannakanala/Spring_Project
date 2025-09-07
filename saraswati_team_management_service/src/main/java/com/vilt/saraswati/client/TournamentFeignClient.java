//package com.vilt.saraswati.client;
//
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.http.ResponseEntity;
//
//import com.vilt.saraswati.dto.TournamentResponseDTO;
//import java.util.List;
//
//@FeignClient(name = "tournament-service", path = "/tournaments")
//public interface TournamentFeignClient {
//
//    @GetMapping
//    ResponseEntity<List<TournamentResponseDTO>> getAllTournaments();
//}
