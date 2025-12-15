package com.techtrack.controllers;

import com.techtrack.dtos.LocationDto;
import com.techtrack.dtos.UpdateLocationDto;
import com.techtrack.exception.LocationNotFoundException;
import com.techtrack.services.LocatieServices;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("location")
public class LocatieController {

    private final LocatieServices locatieServices;

    @PostMapping
    public ResponseEntity<LocationDto> createLocation(
            @Valid @RequestBody LocationDto request) {
        LocationDto locationDto = locatieServices.createLocation(request);
        return ResponseEntity.ok().body(locationDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LocationDto> updateLocation(
            @PathVariable long id,
            @Valid @RequestBody UpdateLocationDto request
    ) {
        LocationDto locationDto = locatieServices.updateLocation(request, id);
        return ResponseEntity.ok().body(locationDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LocationDto> getLocation
            (@PathVariable long id) {
        LocationDto locationDto = locatieServices.getLocation(id);
        return ResponseEntity.ok().body(locationDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLocation(@PathVariable long id) {
        locatieServices.deleteLocation(id);
        return ResponseEntity.noContent().build();
    }

}
