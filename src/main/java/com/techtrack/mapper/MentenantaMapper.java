package com.techtrack.mapper;

import com.techtrack.dtos.MentenantaRequest;
import com.techtrack.dtos.MentenantaResponse;
import com.techtrack.entity.Mentenanta;


public class MentenantaMapper {

    public static MentenantaResponse toDto(Mentenanta mentenanta) {
        return MentenantaResponse.builder()
                .cost(mentenanta.getCost())
                .echipamentId(mentenanta.getEchipament().getDenumire())
                .descriereProblema(mentenanta.getDescriereProblema())
                .dataRevenire(mentenanta.getDataRevenire())
                .dataTrimitere(mentenanta.getDataTrimitere())
                .status(mentenanta.getStatus())
                .build();
    }

    public static Mentenanta toEntity(MentenantaRequest mentenanta) {
        return Mentenanta.builder()
                .cost(mentenanta.getCost())
                .descriereProblema(mentenanta.getDescriereProblema())
                .dataRevenire(mentenanta.getDataRevenire())
                .dataTrimitere(mentenanta.getDataTrimitere())
                .status(mentenanta.getStatus())
                .build();
    }

}
