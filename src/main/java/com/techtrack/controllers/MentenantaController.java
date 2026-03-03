package com.techtrack.controllers;

import com.techtrack.dtos.MentenantaResponse;
import com.techtrack.dtos.MentenantaRequest;
import com.techtrack.entity.Status;
import com.techtrack.mapper.MentenantaMapper;
import com.techtrack.services.MentenantaServices;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/mentenanta")
public class MentenantaController {

    private final MentenantaServices mentenantaServices;

    @PostMapping
    public ResponseEntity<MentenantaResponse> createMentenanta(
            @Valid @RequestBody MentenantaRequest request)
    {
         return ResponseEntity.ok().body(MentenantaMapper
                 .toDto(mentenantaServices.createMentenanta(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MentenantaResponse> updateMentenanta(
            @Valid @RequestBody MentenantaRequest request,
            @PathVariable Long id)
    {
        return ResponseEntity.ok().body(MentenantaMapper
                .toDto(mentenantaServices.updateMentenanta(request, id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMentenanta(
            @PathVariable Long id)
    {
        mentenantaServices.deleteMentenanta(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MentenantaResponse> getMentenanta(
            @PathVariable Long id)
    {
        return ResponseEntity.ok().body(MentenantaMapper
                .toDto(mentenantaServices.getMentenanta(id)));
    }

    @GetMapping("/status")
    public ResponseEntity<?> getMentenantaByStatus(
            @RequestParam Status status)
    {
        List<MentenantaResponse> mentenanta =
                mentenantaServices
                        .findByStatus(status)
                        .stream()
                        .map(MentenantaMapper::toDto)
                        .toList();
        return ResponseEntity.ok().body(mentenanta);
    }



}
