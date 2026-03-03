package com.techtrack.controllers;

import com.techtrack.dtos.LocationResponse;
import com.techtrack.dtos.LocationRequest;
import com.techtrack.mapper.LocatieMapper;
import com.techtrack.services.LocatieServices;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("location")
public class LocatieController {
    private final LocatieServices locatieServices;

    @PostMapping
    public ResponseEntity<LocationResponse> createLocation(
            @Valid @RequestBody LocationRequest request)
    {
        return ResponseEntity.ok().body(LocatieMapper
                .toDto(locatieServices.createLocation(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LocationResponse> updateLocation(
            @PathVariable long id,
            @Valid @RequestBody LocationRequest request)
    {
        return ResponseEntity.ok().body(LocatieMapper
                .toDto(locatieServices.updateLocation(request, id)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LocationResponse> getLocation
            (@PathVariable long id)
    {
        return ResponseEntity.ok().body(LocatieMapper
                .toDto(locatieServices.getLocation(id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLocation(
            @PathVariable long id)
    {
        locatieServices.deleteLocation(id);
        return ResponseEntity.noContent().build();
    }

}
