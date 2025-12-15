package com.techtrack.dtos;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateLocationDto {
    @NotEmpty(message = "this must be completed")
    private String denumire;
    @NotEmpty(message = "this must be completed")
    private String cladire;
    @NotNull(message = "complete this field")
    private byte etaj;
    @NotEmpty(message = "this must be completed")
    private String departament;
}
