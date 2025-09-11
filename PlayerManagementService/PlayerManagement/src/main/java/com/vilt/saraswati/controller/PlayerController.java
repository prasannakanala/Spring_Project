package com.vilt.saraswati.controller;

import com.vilt.saraswati.dto.PlayerDto;
import com.vilt.saraswati.Model.PreferredPosition;
import com.vilt.saraswati.Model.Skill_Level;
import com.vilt.saraswati.Service.PlayerServiceImpl;
import com.vilt.saraswati.dto.UpdateEmailDto;
import com.vilt.saraswati.dto.UpdateNameDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/players")
public class PlayerController {

    private final PlayerServiceImpl playerService;

    @Autowired
    public PlayerController(PlayerServiceImpl playerService) {
        this.playerService = playerService;
    }

    // Get Player by ID
    @GetMapping("/{id}")
    public ResponseEntity<PlayerDto> getPlayer(@PathVariable long id) {
        return ResponseEntity.ok(playerService.getPlayer(id));
    }

    // Register new Player
    @PostMapping("/register")
    public ResponseEntity<PlayerDto> savePlayer(@Valid @RequestBody PlayerDto playerDto) {
        return ResponseEntity.ok(playerService.savePlayer(playerDto));
    }

    // Update Contact Number
    @PutMapping("/{id}/contact")
    public ResponseEntity<PlayerDto> updateContact(
            @PathVariable long id,
            @RequestBody Map<String, String> request) {
        return ResponseEntity.ok(playerService.updatePlayerContactNo(id, request.get("contactNo")));
    }

    // Update Name
    @PutMapping("/{id}/name")
    public ResponseEntity<PlayerDto> updateName(
            @PathVariable long id,
            @RequestBody UpdateNameDto request) {
        return ResponseEntity.ok(playerService.updatePlayerName(id, request.getName()));
    }

    // Update Email
    @PutMapping("/{id}/email")
    public ResponseEntity<PlayerDto> updateEmail(
            @PathVariable long id,
            @Valid @RequestBody UpdateEmailDto request) {
        return ResponseEntity.ok(playerService.updatePlayerEmail(id, request.getEmail()));
    }



    // Update DOB
    @PutMapping("/{id}/dob")
    public ResponseEntity<PlayerDto> updateDob(
            @PathVariable long id,
            @RequestBody Map<String, String> request) {
        LocalDate dob = LocalDate.parse(request.get("dob")); // expects yyyy-MM-dd
        return ResponseEntity.ok(playerService.updatePlayerDob(id, dob));
    }

    // Update Skill Level
    @PutMapping("/{id}/skill")
    public ResponseEntity<PlayerDto> updateSkill(
            @PathVariable long id,
            @RequestBody Map<String, String> request) {
        return ResponseEntity.ok(playerService.updatePlayerSkillLevel(id, request.get("skillLevel")));
    }

    // Update Preferred Position
    @PutMapping("/{id}/position")
    public ResponseEntity<PlayerDto> updatePosition(
            @PathVariable long id,
            @RequestBody Map<String, String> request) {
        return ResponseEntity.ok(playerService.updatePlayerPreferredPosition(id, request.get("preferredPosition")));
    }

    // Update Team ID
    @PutMapping("/{id}/team")
    public ResponseEntity<PlayerDto> updateTeam(
            @PathVariable long id,
            @RequestBody Map<String, Integer> request) {
        return ResponseEntity.ok(playerService.updatePlayerTeam(id, request.get("teamId")));
    }

    // Get Player Stats
    @GetMapping("/{id}/stats")
    public ResponseEntity<Object> getStats(@PathVariable Long id) {
        return ResponseEntity.ok(playerService.getStatsFromPlayer(id));
    }

    // ✅ Get all players for a team
    @GetMapping("/team/{teamId}")
    public ResponseEntity<List<PlayerDto>> getPlayersByTeam(@PathVariable int teamId) {
        return ResponseEntity.ok(playerService.getPlayersByTeam(teamId));
    }
//    @GetMapping("/{name}")
//    public ResponseEntity<PlayerDto> getPlayerbyName(@PathVariable String name) {
//        return ResponseEntity.ok(playerService.getPlayerbyName(name));
//    }

    // Delete Player by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePlayer(@PathVariable long id) {
        playerService.deletePlayer(id);
        return ResponseEntity.ok("Player with ID " + id + " has been deleted successfully.");
    }

}
