package com.newlife.api.controller;

import com.newlife.api.dto.CharacterResponse;
import com.newlife.api.dto.ChooseRequest;
import com.newlife.api.dto.ChooseResponse;
import com.newlife.api.dto.CreateCharacterRequest;
import com.newlife.api.dto.NextYearResponse;
import com.newlife.api.service.LifeSimulationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mvp/character")
@RequiredArgsConstructor
public class MvpCharacterController {

    private final LifeSimulationService lifeSimulationService;

    @PostMapping("/new")
    public ResponseEntity<CharacterResponse> createCharacter(
            @RequestBody(required = false) CreateCharacterRequest request) {
        CharacterResponse response = lifeSimulationService.createNewCharacter(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/{id}/next-year")
    public ResponseEntity<NextYearResponse> nextYear(@PathVariable Long id) {
        return ResponseEntity.ok(lifeSimulationService.nextYear(id));
    }

    @PostMapping("/{id}/choose")
    public ResponseEntity<ChooseResponse> choose(
            @PathVariable Long id,
            @Valid @RequestBody ChooseRequest request) {
        return ResponseEntity.ok(lifeSimulationService.choose(id, request));
    }
}
