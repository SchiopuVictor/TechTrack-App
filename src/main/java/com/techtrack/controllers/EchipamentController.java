package com.techtrack.controllers;

import com.techtrack.dtos.EchipamentDto;
import com.techtrack.dtos.UpdateEchipamentDto;
import com.techtrack.entity.Stare;
import com.techtrack.exception.*;
import com.techtrack.services.EchipamentServices;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/echipament")
@AllArgsConstructor
public class EchipamentController {
    private final EchipamentServices echipamentServices;

    @PostMapping
    public ResponseEntity<EchipamentDto> createEchimapent(
            @Valid @RequestBody EchipamentDto request
    ) {
        EchipamentDto echipamentDto = echipamentServices.createEchipament(request);
        return ResponseEntity.ok().body(echipamentDto);
    }

    @GetMapping("/tip")
    public ResponseEntity<?> getEchipamentByTip(@RequestParam String tip) {

        List<EchipamentDto> echipamentDto = echipamentServices.findByTip(tip);
        return ResponseEntity.ok().body(echipamentDto);
    }

    @GetMapping("/model")
    public ResponseEntity<?> getEchipamentByModel(@RequestParam String model) {
        List<EchipamentDto> echipamentDto = echipamentServices.finByModel(model);
        return ResponseEntity.ok().body(echipamentDto);
    }

    @GetMapping("/stare")
    public ResponseEntity<?> getEchipamentByStare(@RequestParam Stare stare) {
        List<EchipamentDto> echipamentDto = echipamentServices.findByStare(stare);
        return ResponseEntity.ok().body(echipamentDto);
    }


    @GetMapping("/{id}")
    public ResponseEntity<EchipamentDto> getEchipament(
            @PathVariable Long id
    ) {
        EchipamentDto echipamentDto = echipamentServices.getEchipament(id);
        return ResponseEntity.ok().body(echipamentDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EchipamentDto> updateEchimapent(
            @PathVariable Long id,
            @Valid @RequestBody UpdateEchipamentDto request
    ) {
        EchipamentDto echipamentDto = echipamentServices.updateEchipament(request, id);
        return ResponseEntity.ok().body(echipamentDto);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEchimapent(@PathVariable Long id) {
        echipamentServices.deleteEchipament(id);
        return ResponseEntity.noContent().build();
    }


}
