package com.techtrack.services;

import com.techtrack.dtos.TransferDto;
import com.techtrack.dtos.UpdateTransferDto;
import com.techtrack.entity.Angajat;
import com.techtrack.entity.Echipament;
import com.techtrack.entity.Transfer;
import com.techtrack.exception.AngajatNotFoundException;
import com.techtrack.exception.EchipamentNotFoundException;
import com.techtrack.exception.TransferNotFoundException;
import com.techtrack.mapper.TransferMapper;
import com.techtrack.repository.AngajatRepository;
import com.techtrack.repository.EchipamentRepository;
import com.techtrack.repository.TransferRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransferServices {
    private final TransferRepository transferRepository;
    private final EchipamentRepository echipamentRepository;
    private final AngajatRepository angajatRepository;

    @Transactional
    public TransferDto createTransfer(TransferDto request) {
        Transfer transfer = TransferMapper.toEntity(request);
        Angajat angajat = angajatRepository.findById(request.getEfectuatDe()).orElseThrow(
                AngajatNotFoundException::new);
        Echipament echipament = echipamentRepository.findById(request.getEchipament()).orElseThrow(
                EchipamentNotFoundException::new);
        transfer.setEchipament(echipament);
        transfer.setEfectuatDe(angajat);
        transferRepository.save(transfer);
        return TransferMapper.toDto(transfer);
    }

    @Transactional
    public TransferDto updateTransfer(UpdateTransferDto request, Long id) {
        Transfer transfer = transferRepository.findById(id).orElseThrow(
                TransferNotFoundException::new);
        Angajat angajat = angajatRepository.findById(request.getEfectuatDe()).orElseThrow(
                AngajatNotFoundException::new);
        Echipament echipament = echipamentRepository.findById(request.getEchipament()).orElseThrow(
                AngajatNotFoundException::new);

        transfer.setEchipament(echipament);
        transfer.setEfectuatDe(angajat);
        transfer.setDataTransfer(request.getDataTransfer());
        transfer.setLocatieVeche(request.getLocatieVeche());
        transfer.setLocatieNoua(request.getLocatieNoua());
        transferRepository.save(transfer);
        return TransferMapper.toDto(transfer);
    }

    public TransferDto getTransfer(Long id) {
        Transfer  transfer = transferRepository.findById(id).orElseThrow(
                TransferNotFoundException::new);
        return TransferMapper.toDto(transfer);
    }

    @Transactional
    public void deleteTransfer(Long id) {
        Transfer transfer = transferRepository.findById(id).orElseThrow(
                TransferNotFoundException::new);
        transferRepository.delete(transfer);
    }
}
