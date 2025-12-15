package com.techtrack.dtos;

import com.techtrack.anotations.Lowercase;
import com.techtrack.entity.Functie;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateAngajatDto {
    @NotEmpty(message = "this must be completed!!")
    private String nume;
    @NotEmpty(message = "this must have a last Name!!")
    private String prenume;
    private Functie functie;
    @Email(message = "this must be an email!!")
    private String email;
    private String password;
    @NotNull(message = "complete this field")
    private Long departament_id;
}
