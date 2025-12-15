package com.techtrack.mapper;

import com.techtrack.dtos.MentenantaDto;
import com.techtrack.entity.Mentenanta;


public class MentenantaMapper {

    public static MentenantaDto toDto(Mentenanta mentenanta) {
        return MentenantaDto.builder()
                .cost(mentenanta.getCost())
                .echipamentId(mentenanta.getEchipament().getId())
                .descriereProblema(mentenanta.getDescriereProblema())
                .dataRevenire(mentenanta.getDataRevenire())
                .dataTrimitere(mentenanta.getDataTrimitere())
                .status(mentenanta.getStatus())
                .build();
    }

    public static Mentenanta toEntity(MentenantaDto mentenanta) {
        return Mentenanta.builder()
                .cost(mentenanta.getCost())
                .descriereProblema(mentenanta.getDescriereProblema())
                .dataRevenire(mentenanta.getDataRevenire())
                .dataTrimitere(mentenanta.getDataTrimitere())
                .status(mentenanta.getStatus())
                .build();
    }

}
