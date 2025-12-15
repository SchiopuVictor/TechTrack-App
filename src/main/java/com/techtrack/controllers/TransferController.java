package com.techtrack.controllers;

import com.techtrack.dtos.TransferDto;
import com.techtrack.dtos.UpdateTransferDto;
import com.techtrack.exception.AngajatNotFoundException;
import com.techtrack.exception.EchipamentNotFoundException;
import com.techtrack.exception.TransferNotFoundException;
import com.techtrack.services.TransferServices;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/transfer")
@AllArgsConstructor
public class TransferController {
    private TransferServices transferServices;

    @PostMapping
    public ResponseEntity<TransferDto> createTransfer(
            @Valid @RequestBody TransferDto request
    ) {
        TransferDto transferDto = transferServices.createTransfer(request);
        return ResponseEntity.ok().body(transferDto);

    }

    @PutMapping("/{id}")
    public ResponseEntity<TransferDto> updateTransfer(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTransferDto request
    ) {
        TransferDto transferDto = transferServices.updateTransfer(request, id);
        return ResponseEntity.ok().body(transferDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransfer(
            @PathVariable Long id
    ) {
        transferServices.deleteTransfer(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransferDto> getTransfer(@PathVariable Long id) {
        TransferDto transferDto = transferServices.getTransfer(id);
        return ResponseEntity.ok().body(transferDto);
    }

}
