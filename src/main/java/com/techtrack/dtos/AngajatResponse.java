package com.techtrack.dtos;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.techtrack.entity.Functie;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AngajatResponse {
    @NotEmpty(message = "this must be completed!!")
    private String nume;
    @NotEmpty(message = "this must have a last Name!!")
    private String prenume;
    private Functie functie;
    @Email(message = "this must be an email!!")
    private String email;
    @JsonIgnore
    private String password;
    @NotNull(message = "complete this field")
    private String departament_id;

}
