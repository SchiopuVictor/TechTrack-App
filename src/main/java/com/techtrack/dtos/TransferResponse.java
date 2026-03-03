package com.techtrack.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class TransferResponse {
    @NotNull(message = "complete this field")
    private String echipament;
    @NotEmpty(message = "Enter the correct previous location!!")
    private String locatieVeche;
    @NotEmpty(message = "Enter the correct new location!!")
    private String locatieNoua;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataTransfer;
    @NotNull(message = "complete this field")
    private String efectuatDe;
}
