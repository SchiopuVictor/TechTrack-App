package com.techtrack.controllers;

import com.techtrack.dtos.DepartamentRequest;
import com.techtrack.dtos.DepartamentResponse;
import com.techtrack.mapper.DepartamentMapper;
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
    public ResponseEntity<DepartamentResponse> createDepartament(
            @Valid @RequestBody DepartamentRequest request)
    {
        return ResponseEntity.ok().body(DepartamentMapper
                .toDto(departamentServices.createDepartament(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartamentResponse> getDepartament(
            @PathVariable Long id)
    {
        return ResponseEntity.ok().body(DepartamentMapper
                .toDto(departamentServices.getDepartament(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartamentResponse> updateDepartament(
            @PathVariable Long id,
            @Valid @RequestBody DepartamentResponse request)
    {
        return ResponseEntity.ok().body(DepartamentMapper
                .toDto(departamentServices.updateDepartament(request,id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartament(
            @PathVariable Long id)
    {
        departamentServices.deleteDepartament(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/denumire")
    public ResponseEntity<?> getDepartamentsByDenumire(
            @RequestParam String denumire)
    {
        List<DepartamentResponse> denumireDto = departamentServices
                .getDepartamentByDenumire(denumire)
                .stream()
                .map(DepartamentMapper::toDto)
                .toList();
        return ResponseEntity.ok().body(denumireDto);
    }

}
