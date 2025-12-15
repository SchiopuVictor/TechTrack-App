package com.techtrack.mapper;

import com.techtrack.dtos.DepartamentDto;
import com.techtrack.entity.Departament;


public class DepartamentMapper {
public static DepartamentDto toDto(Departament departament){
    return DepartamentDto.builder()
            .descriere(departament.getDescriere())
            .denumire(departament.getDenumire())
            .build();
}

    public static Departament toEntity(DepartamentDto departament){
        return Departament.builder()
                .descriere(departament.getDescriere())
                .denumire(departament.getDenumire())
                .build();
    }

}

