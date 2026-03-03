package com.techtrack.dtos;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepartamentResponse {
    @NotEmpty(message = "this must be completed")
    private String denumire;
    @NotEmpty(message = "this field is important!!")
    private String descriere;
}
