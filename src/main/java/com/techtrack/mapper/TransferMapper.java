package com.techtrack.mapper;

import com.techtrack.dtos.TransferDto;
import com.techtrack.entity.Transfer;

public class TransferMapper {

    public static TransferDto toDto(Transfer transfer){
        return TransferDto.builder()
                .dataTransfer(transfer.getDataTransfer())
                .echipament(transfer.getEchipament().getId())
                .locatieVeche(transfer.getLocatieVeche())
                .locatieNoua(transfer.getLocatieNoua())
                .efectuatDe(transfer.getEfectuatDe().getId())
                .build();

    }

    public static Transfer toEntity(TransferDto transfer){
        return Transfer.builder()
                .dataTransfer(transfer.getDataTransfer())
                .locatieVeche(transfer.getLocatieVeche())
                .locatieNoua(transfer.getLocatieNoua())
                .build();

    }


}
