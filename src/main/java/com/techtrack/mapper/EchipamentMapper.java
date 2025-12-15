package com.techtrack.mapper;

import com.techtrack.dtos.EchipamentDto;
import com.techtrack.entity.Echipament;


public class EchipamentMapper {

    public static EchipamentDto toDto(Echipament mentenanta) {
        return EchipamentDto.builder()
                .model(mentenanta.getModel())
                .tip(mentenanta.getTip())
                .stare(mentenanta.getStare())
                .dataAchizitie(mentenanta.getDataAchizitie())
                .denumire(mentenanta.getDenumire())
                .valoare(mentenanta.getValoare())
                .locatieId(mentenanta.getLocatie().getId())
                .angajat_responsabil_id(mentenanta.getAngajatResponsabil().getId())
                .build();

    }

    public static Echipament toEntity(EchipamentDto mentenanta) {
        return Echipament.builder()
                .model(mentenanta.getModel())
                .tip(mentenanta.getTip())
                .stare(mentenanta.getStare())
                .dataAchizitie(mentenanta.getDataAchizitie())
                .denumire(mentenanta.getDenumire())
                .valoare(mentenanta.getValoare())
                .build();
    }
}
