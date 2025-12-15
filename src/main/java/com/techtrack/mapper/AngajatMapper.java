package com.techtrack.mapper;

import com.techtrack.dtos.AngajatDto;
import com.techtrack.dtos.RegisterAngajatRequest;
import com.techtrack.entity.Angajat;


public class AngajatMapper {
    public static AngajatDto toDto(Angajat angajat) {
        return AngajatDto.builder()
                .email(angajat.getEmail())
                .nume(angajat.getNume())
                .functie(angajat.getFunctie())
                .prenume(angajat.getPrenume())
                .departament_id(angajat.getDepartament().getId())
                .build();
    }
    public static Angajat toEntity(RegisterAngajatRequest angajat) {
        return Angajat.builder()
                .email(angajat.getEmail())
                .nume(angajat.getNume())
                .functie(angajat.getFunctie())
                .prenume(angajat.getPrenume())
                .password(angajat.getPassword())
                .build();
    }

}
