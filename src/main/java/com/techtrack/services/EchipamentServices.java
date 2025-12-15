package com.techtrack.services;

import com.techtrack.dtos.EchipamentDto;
import com.techtrack.dtos.UpdateEchipamentDto;
import com.techtrack.entity.Angajat;
import com.techtrack.entity.Echipament;
import com.techtrack.entity.Locatie;
import com.techtrack.entity.Stare;
import com.techtrack.exception.*;
import com.techtrack.mapper.EchipamentMapper;
import com.techtrack.repository.AngajatRepository;
import com.techtrack.repository.EchipamentRepository;
import com.techtrack.repository.LocatieRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EchipamentServices {
    private final EchipamentRepository echipamentRepository;
    private final LocatieRepository locatieRepository;
    private final AngajatRepository angajatRepository;

    @Transactional
    public EchipamentDto createEchipament(EchipamentDto request) {
        Locatie locatie = locatieRepository.findById(request.getLocatieId()).orElseThrow(
                LocationNotFoundException::new);
        Angajat angajat = angajatRepository.findById(request.getAngajat_responsabil_id()).orElseThrow(
                AngajatNotFoundException::new);
        Echipament echipament = EchipamentMapper.toEntity(request);
        echipament.setAngajatResponsabil(angajat);
        echipament.setLocatie(locatie);
        echipamentRepository.save(echipament);
        return EchipamentMapper.toDto(echipament);

    }

    public List<EchipamentDto> finByModel(String model) {
        List<Echipament> echipament = echipamentRepository.findByModel(model);
        if (echipament.isEmpty()) {
            throw new EchipamentModelNotFoundException();
        }
        return echipament.stream().map(EchipamentMapper::toDto).toList();
    }

    public List<EchipamentDto>findByStare(Stare stare) {
        List<Echipament> echipament = echipamentRepository.findByStare(stare);
        if (echipament.isEmpty()) {
            throw new EchipamentStareNotFoundException();
        }
        return echipament.stream().map(EchipamentMapper::toDto).toList();
    }

    public List<EchipamentDto> findByTip(String tip) {
        List<Echipament> echipament = echipamentRepository.findByTip(tip);
        if (echipament.isEmpty()) {
            throw new EchipamentTipNotFoundException();
        }
        return echipament.stream().map(EchipamentMapper::toDto).toList();
    }

    @Transactional
    public EchipamentDto updateEchipament(UpdateEchipamentDto request, Long id) {
        Echipament echipament = echipamentRepository.findById(id).orElseThrow(
                EchipamentNotFoundException::new);
        Angajat angajat = angajatRepository.findById(request.getAngajat_responsabil_id()).orElseThrow(
                AngajatNotFoundException::new);
        Locatie locatie = locatieRepository.findById(request.getLocatieId()).orElseThrow(
                LocationNotFoundException::new);
        echipament.setAngajatResponsabil(angajat);
        echipament.setLocatie(locatie);
        echipament.setDenumire(request.getDenumire());
        echipament.setModel(request.getModel());
        echipament.setTip(request.getTip());
        echipament.setDataAchizitie(request.getDataAchizitie());
        echipament.setValoare(request.getValoare());
        echipament.setStare(request.getStare());
        echipamentRepository.save(echipament);
        return EchipamentMapper.toDto(echipament);
    }

    @Transactional
    public void deleteEchipament(Long id) {
        Echipament echipament = echipamentRepository.findById(id).orElseThrow(
                EchipamentNotFoundException::new);
        echipamentRepository.delete(echipament);
    }

    public EchipamentDto getEchipament(Long id) {
        Echipament echipament = echipamentRepository.findById(id).orElseThrow(
                EchipamentNotFoundException::new);
        return EchipamentMapper.toDto(echipament);
    }

}
