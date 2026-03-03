package com.techtrack.mapper;

import com.techtrack.dtos.AngajatRequest;
import com.techtrack.dtos.AngajatResponse;
import com.techtrack.entity.Angajat;


public class AngajatMapper {
    public static AngajatResponse toDto(Angajat angajat) {
        return AngajatResponse.builder()
                .email(angajat.getEmail())
                .nume(angajat.getNume())
                .functie(angajat.getFunctie())

                .prenume(angajat.getPrenume())
                .departament_id(angajat.getDepartament().getDenumire())
                .build();
    }
    public static Angajat toEntity(AngajatRequest angajat) {
        return Angajat.builder()
                .email(angajat.getEmail())
                .password(angajat.getPassword())
                .nume(angajat.getNume())
                .functie(angajat.getFunctie())
                .prenume(angajat.getPrenume())
                .build();
    }

}
