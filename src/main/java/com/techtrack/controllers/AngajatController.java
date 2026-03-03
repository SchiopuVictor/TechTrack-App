package com.techtrack.controllers;

import com.techtrack.dtos.AngajatRequest;
import com.techtrack.dtos.AngajatResponse;
import com.techtrack.entity.Functie;
import com.techtrack.mapper.AngajatMapper;
import com.techtrack.services.AngajatServices;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/angajat")
public class AngajatController {
    private final AngajatServices angajatServices;

    @PostMapping
    public ResponseEntity<AngajatResponse> createAngajat(
            @Valid @RequestBody AngajatRequest request)
    {
        return ResponseEntity.ok().body(AngajatMapper
                .toDto(angajatServices.createAngajat(request)));
    }

    @GetMapping("/fullname")
    public ResponseEntity<List<AngajatResponse>> getAngajatByNameAndPrenume(
            @RequestParam String name, @RequestParam String prenume){
        List<AngajatResponse> angajat = angajatServices
                .getAngajatsByNumeAndPrenume(name, prenume)
                .stream()
                .map(AngajatMapper::toDto)
                .toList();
        return ResponseEntity.ok().body(angajat);
    }

    @GetMapping("/functie")
    public ResponseEntity<List<AngajatResponse>> findAngajatByFunctie(
            @RequestParam Functie functie) {
        List<AngajatResponse> angajat = angajatServices.
                getAngajatsByFunctie(functie)
                .stream()
                .map(AngajatMapper::toDto)
                .toList();
        return ResponseEntity.ok().body(angajat);
    }

    @GetMapping("/nume")
    public ResponseEntity<List<AngajatResponse>> findAngajatByNume(
            @RequestParam String nume)
    {
        List<AngajatResponse> angajatRequest = angajatServices
                .getAngajatsByName(nume)
                .stream()
                .map(AngajatMapper::toDto)
                .toList();
        return ResponseEntity.ok().body(angajatRequest);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AngajatResponse> getAngajat(
            @PathVariable Long id) {
        return ResponseEntity.ok().body(AngajatMapper
                .toDto(angajatServices.getAngajat(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AngajatResponse> updateAngajat(
            @PathVariable Long id,
            @Valid @RequestBody AngajatRequest request)
    {
        return ResponseEntity.ok().body(AngajatMapper
                .toDto(angajatServices.updateAngajat(id,request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAngajat(
            @PathVariable Long id)
    {
        angajatServices.deleteAngajat(id);
        return ResponseEntity.noContent().build();
    }
}
