package com.techtrack.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateTransferDto {
    @NotNull(message = "complete this field")
    private long echipament;
    @NotEmpty(message = "Enter the correct previous location!!")
    private String locatieVeche;
    @NotEmpty(message = "Enter the correct new location!!")
    private String locatieNoua;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataTransfer;
    @NotNull(message = "complete this field")
    private Long efectuatDe;
}
