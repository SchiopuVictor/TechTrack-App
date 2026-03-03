package com.techtrack.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.techtrack.anotations.ValidStare;
import com.techtrack.entity.Stare;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class EchipamentResponse {
    @NotEmpty(message = "this field is important!!")
    private String denumire;
    @NotEmpty(message = "this must be completed")
    private String tip;
    @NotEmpty(message = "this must be completed")
    private String model;
    @ValidStare(message = "this must an element from here!!")
    private Stare stare;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataAchizitie;
    @NotNull(message = "complete this field")
    @Positive(message = "mai mare ca 0")
    private double valoare;
    @NotNull(message = "complete this field")
    private String locatieId;
    @NotNull(message = "complete this field")
    private String angajat_responsabil_id;
}
