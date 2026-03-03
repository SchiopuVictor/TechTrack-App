package com.techtrack.controllers;

import com.techtrack.dtos.TransferResponse;
import com.techtrack.dtos.TransferRequest;
import com.techtrack.mapper.TransferMapper;
import com.techtrack.services.TransferServices;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transfer")
@AllArgsConstructor
public class TransferController {
    private TransferServices transferServices;

    @PostMapping
    public ResponseEntity<TransferResponse> createTransfer(
            @Valid @RequestBody TransferRequest request)
    {
        return ResponseEntity.ok().body(TransferMapper
                .toDto(transferServices.createTransfer(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransferResponse> updateTransfer(
            @PathVariable Long id,
            @Valid @RequestBody TransferRequest request)
    {
        return ResponseEntity.ok().body(TransferMapper
                .toDto(transferServices.updateTransfer(request, id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransfer(
            @PathVariable Long id)
    {
        transferServices.deleteTransfer(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransferResponse> getTransfer(
            @PathVariable Long id)
    {
        return ResponseEntity.ok().body(TransferMapper
                .toDto(transferServices.getTransfer(id)));
    }

}
