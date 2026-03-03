package com.techtrack.mapper;

import com.techtrack.dtos.EchipamentRequest;
import com.techtrack.dtos.EchipamentResponse;
import com.techtrack.entity.Echipament;


public class EchipamentMapper {

    public static EchipamentResponse toDto(Echipament mentenanta) {
        return EchipamentResponse.builder()
                .model(mentenanta.getModel())
                .tip(mentenanta.getTip())
                .stare(mentenanta.getStare())
                .dataAchizitie(mentenanta.getDataAchizitie())
                .denumire(mentenanta.getDenumire())
                .valoare(mentenanta.getValoare())
                .locatieId(mentenanta.getLocatie().getDenumire())
                .angajat_responsabil_id(
                        mentenanta.getAngajatResponsabil().getNume() +" " +
                        mentenanta.getAngajatResponsabil().getPrenume())
                .build();

    }

    public static Echipament toEntity(EchipamentRequest mentenanta) {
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
