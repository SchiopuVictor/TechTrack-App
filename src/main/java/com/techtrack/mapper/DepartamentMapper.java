package com.techtrack.mapper;

import com.techtrack.dtos.DepartamentRequest;
import com.techtrack.dtos.DepartamentResponse;
import com.techtrack.entity.Departament;


public class DepartamentMapper {
public static DepartamentResponse toDto(Departament departament){
    return DepartamentResponse.builder()
            .descriere(departament.getDescriere())
            .denumire(departament.getDenumire())
            .build();
}

    public static Departament toEntity(DepartamentRequest departament){
        return Departament.builder()
                .descriere(departament.getDescriere())
                .denumire(departament.getDenumire())
                .build();
    }

}

