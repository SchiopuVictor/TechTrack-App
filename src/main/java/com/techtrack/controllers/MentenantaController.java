package com.techtrack.controllers;

import com.techtrack.dtos.MentenantaDto;
import com.techtrack.dtos.UpdateMentenantaDto;
import com.techtrack.entity.Mentenanta;
import com.techtrack.entity.Status;
import com.techtrack.exception.EchipamentNotFoundException;
import com.techtrack.exception.MentenantaStatusNotFoundException;
import com.techtrack.services.MentenantaServices;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/mentenanta")
public class MentenantaController {

    private final MentenantaServices mentenantaServices;

    @PostMapping
    public ResponseEntity<MentenantaDto> createMentenanta(
            @Valid @RequestBody MentenantaDto request
    ) {
        MentenantaDto mentenantaDto = mentenantaServices.createMentenanta(request);
        return ResponseEntity.ok().body(mentenantaDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MentenantaDto> updateMentenanta(
            @Valid @RequestBody UpdateMentenantaDto request,
            @PathVariable Long id) {
        MentenantaDto mentenantaDto = mentenantaServices.updateMentenanta(request, id);
        return ResponseEntity.ok().body(mentenantaDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMentenanta(
            @PathVariable Long id
    ) {
        mentenantaServices.deleteMentenanta(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MentenantaDto> getMentenanta(@PathVariable Long id) {
        MentenantaDto mentenantaDto = mentenantaServices.getMentenanta(id);
        return ResponseEntity.ok().body(mentenantaDto);
    }

    @GetMapping("/status")
    public ResponseEntity<?> getMentenantaByStatus(@RequestParam Status status) {
        List<MentenantaDto> mentenantaDto = mentenantaServices.findByStatus(status);
        return ResponseEntity.ok().body(mentenantaDto);
    }



}
