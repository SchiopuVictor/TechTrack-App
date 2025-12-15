package com.techtrack.controllers;

import com.techtrack.dtos.DepartamentDto;
import com.techtrack.dtos.UpdateDepartamentDto;
import com.techtrack.services.DepartamentServices;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/dep")
public class DepartamentController {
    private final DepartamentServices departamentServices;

    @PostMapping
    public ResponseEntity<DepartamentDto> createDepartament(
            @Valid @RequestBody DepartamentDto request) {
        DepartamentDto departamentDto = departamentServices.createDepartament(request);
        return ResponseEntity.ok().body(departamentDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartamentDto> getDepartament(
            @PathVariable Long id
    ) {
        DepartamentDto departamentDto = departamentServices.getDepartament(id);
        return ResponseEntity.ok().body(departamentDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartamentDto> updateDepartament(
            @PathVariable Long id,
            @Valid @RequestBody UpdateDepartamentDto request) {
        DepartamentDto departamentDto = departamentServices.updateDepartament(request, id);
        return ResponseEntity.ok().body(departamentDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartament(
            @PathVariable Long id) {
        departamentServices.deleteDepartament(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/denumire")
    public ResponseEntity<?> getDepartamentsByDenumire(
            @RequestParam String denumire) {
        List<DepartamentDto> denumireDto = departamentServices.getDepartamentByDenumire(denumire);
        return ResponseEntity.ok().body(denumireDto);
    }

}
