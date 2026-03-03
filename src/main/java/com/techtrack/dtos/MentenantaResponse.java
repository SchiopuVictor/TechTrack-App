package com.techtrack.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.techtrack.anotations.ValidStatus;
import com.techtrack.entity.Status;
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

public class MentenantaResponse {
    @NotNull(message = "complete this field")
    private String echipamentId;
    @NotEmpty(message = "this must be completed")
    private String descriereProblema;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataTrimitere;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataRevenire;
    @NotNull(message = "complete this field")
    @Positive(message = "greater than 0")
    private double cost;
    @ValidStatus(message = "this must be from the list!!")
    private Status status;
}
