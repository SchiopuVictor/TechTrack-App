package com.techtrack.mapper;

import com.techtrack.dtos.TransferRequest;
import com.techtrack.dtos.TransferResponse;
import com.techtrack.entity.Transfer;

public class TransferMapper {

    public static TransferResponse toDto(Transfer transfer){
        return TransferResponse.builder()
                .dataTransfer(transfer.getDataTransfer())
                .echipament(transfer.getEchipament().getDenumire())
                .locatieVeche(transfer.getLocatieVeche())
                .locatieNoua(transfer.getLocatieNoua())
                .efectuatDe(transfer.getEfectuatDe().getNume()+" "+
                            transfer.getEfectuatDe().getPrenume())
                .build();
    }

    public static Transfer toEntity(TransferRequest transfer){
        return Transfer.builder()
                .dataTransfer(transfer.getDataTransfer())
                .locatieVeche(transfer.getLocatieVeche())
                .locatieNoua(transfer.getLocatieNoua())
                .build();

    }


}
