package com.techtrack.controllers;

import com.techtrack.dtos.EchipamentRequest;
import com.techtrack.dtos.EchipamentResponse;
import com.techtrack.entity.Stare;
import com.techtrack.mapper.EchipamentMapper;
import com.techtrack.services.EchipamentServices;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/echipament")
@AllArgsConstructor
public class EchipamentController {
    private final EchipamentServices echipamentServices;

    @PostMapping
    public ResponseEntity<EchipamentResponse> createEchimapent(
            @Valid @RequestBody EchipamentRequest request)
    {
        return ResponseEntity.ok().body(EchipamentMapper
                .toDto(echipamentServices.createEchipament(request)));
    }

    @GetMapping("/tip")
    public ResponseEntity<List<EchipamentResponse>> getEchipamentByTip(
            @RequestParam String tip)
    {
        List<EchipamentResponse> echipament = echipamentServices
                .findByTip(tip)
                .stream()
                .map(EchipamentMapper::toDto)
                .toList();
        return ResponseEntity.ok().body(echipament);
    }

    @GetMapping("/model")
    public ResponseEntity<List<EchipamentResponse>> getEchipamentByModel(
            @RequestParam String model)
    {
        List<EchipamentResponse> echipament = echipamentServices
                .finByModel(model)
                .stream()
                .map(EchipamentMapper::toDto)
                .toList();
        return ResponseEntity.ok().body(echipament);
    }

    @GetMapping("/stare")
    public ResponseEntity<List<EchipamentResponse>> getEchipamentByStare(
            @RequestParam Stare stare)
    {
        List<EchipamentResponse> echipament = echipamentServices
                .findByStare(stare)
                .stream()
                .map(EchipamentMapper::toDto)
                .toList();
        return ResponseEntity.ok().body(echipament);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EchipamentResponse> getEchipament(
            @PathVariable Long id)
    {
        return ResponseEntity.ok().body(EchipamentMapper
                .toDto(echipamentServices.getEchipament(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EchipamentResponse> updateEchimapent(
            @PathVariable Long id,
            @Valid @RequestBody EchipamentRequest request)
    {
        return ResponseEntity.ok().body(EchipamentMapper
                .toDto(echipamentServices.updateEchipament(request,id)));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEchimapent(@PathVariable Long id)
    {
        echipamentServices.deleteEchipament(id);
        return ResponseEntity.noContent().build();
    }


}
