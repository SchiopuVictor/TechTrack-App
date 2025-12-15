package com.techtrack.dtos;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class UpdateDepartamentDto {
    @NotEmpty(message = "this must be completed")
    private String denumire;
    @NotEmpty(message = "this field is important!!")
    private String descriere;
}
