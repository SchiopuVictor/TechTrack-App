package com.techtrack.controllers;

import com.techtrack.dtos.AngajatDto;
import com.techtrack.dtos.RegisterAngajatRequest;
import com.techtrack.dtos.UpdateAngajatDto;
import com.techtrack.entity.Functie;
import com.techtrack.exception.*;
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
    public ResponseEntity<AngajatDto> createAngajat(
            @Valid @RequestBody RegisterAngajatRequest request
    ) {
        AngajatDto angajatDto = angajatServices.createAngajat(request);
        return ResponseEntity.ok().body(angajatDto);
    }

    @GetMapping("/fullname")
    public ResponseEntity<?> getAngajatByNameAndPrenume(
            @RequestParam String name, @RequestParam String prenume){
        List<AngajatDto> angajatDto = angajatServices.getAngajatsByNumeAndPrenume(name, prenume);
        return ResponseEntity.ok().body(angajatDto);
    }

    @GetMapping("/functie")
    public ResponseEntity<?> findAngajatByFunctie(
            @RequestParam Functie functie) {
        List<AngajatDto> angajatDto = angajatServices.getAngajatsByFunctie(functie);
        return ResponseEntity.ok().body(angajatDto);
    }

    @GetMapping("/nume")
    public ResponseEntity<?> findAngajatByNume(@RequestParam String nume) {
        List<AngajatDto> angajatDto = angajatServices.getAngajatsByName(nume);
        return ResponseEntity.ok().body(angajatDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AngajatDto> getAngajat(
            @PathVariable Long id) {
        AngajatDto angajatDto = angajatServices.getAngajat(id);
        return ResponseEntity.ok().body(angajatDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AngajatDto> updateAngajat(
            @PathVariable Long id,
            @Valid @RequestBody UpdateAngajatDto request
    ) {
        AngajatDto angajatDto = angajatServices.updateAngajat(id, request);
        return ResponseEntity.ok().body(angajatDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAngajat(
            @PathVariable Long id
    ) {
        angajatServices.deleteAngajat(id);
        return ResponseEntity.noContent().build();
    }
}
