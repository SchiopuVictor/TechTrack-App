package com.techtrack.services;

import com.techtrack.dtos.AngajatDto;
import com.techtrack.dtos.RegisterAngajatRequest;
import com.techtrack.dtos.UpdateAngajatDto;
import com.techtrack.entity.Angajat;
import com.techtrack.entity.Departament;
import com.techtrack.entity.Functie;
import com.techtrack.exception.*;
import com.techtrack.mapper.AngajatMapper;
import com.techtrack.repository.AngajatRepository;
import com.techtrack.repository.DepartamentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AngajatServices {
    private final AngajatRepository angajatRepository;
    private final DepartamentRepository  departamentRepository;
    private final PasswordEncoder passwordEncoder;


    public AngajatDto getAngajat(Long id) {
        Angajat angajat = angajatRepository.findById(id).orElseThrow(
                AngajatNotFoundException::new);
        return AngajatMapper.toDto(angajat);
    }

    @Transactional
    public AngajatDto createAngajat(RegisterAngajatRequest request) {
        Departament departament = departamentRepository.findById(request.getDepartament_id()).orElseThrow(
                DepartmentNotFoundException::new);
        Angajat angajat = AngajatMapper.toEntity(request);
        angajat.setDepartament(departament);
        angajat.setPassword(passwordEncoder.encode(angajat.getPassword()));
        angajatRepository.save(angajat);
        return AngajatMapper.toDto(angajat);
    }

    @Transactional
    public AngajatDto updateAngajat(Long id, UpdateAngajatDto request) {
        Angajat angajat = angajatRepository.findById(id).orElseThrow(
                AngajatNotFoundException::new);

        Departament departament = departamentRepository.findById(request.getDepartament_id()).orElseThrow(
                DepartmentNotFoundException::new);

        angajat.setDepartament(departament);
        angajat.setNume(request.getNume());
        angajat.setPrenume(request.getPrenume());
        angajat.setFunctie(request.getFunctie());
        angajat.setEmail(request.getEmail());
        angajatRepository.save(angajat);
        return AngajatMapper.toDto(angajat);
    }

    @Transactional
    public void deleteAngajat(Long id) {
        Angajat angajat = angajatRepository.findById(id).orElseThrow(
                AngajatNotFoundException::new);
        angajatRepository.delete(angajat);
    }

    public List<AngajatDto> getAngajatsByFunctie(Functie functie) {
        List<Angajat> angajatFunctie = angajatRepository.findByFunctie(functie);
        if (angajatFunctie.isEmpty()) {
            throw new FunctieNotFoundException();
        }
        return angajatFunctie.stream().map(AngajatMapper::toDto).toList();
    }

    public List<AngajatDto> getAngajatsByName(String nume) {
        List<Angajat> angajatDto =angajatRepository.findByNume(nume);
        if (angajatDto.isEmpty()) {
            throw new AngajatNumeNotFoundException();
        }

        return  angajatDto.stream().map(AngajatMapper::toDto).toList();
    }

    public List<AngajatDto> getAngajatsByNumeAndPrenume(String nume, String prenume) {
        List<Angajat> angajat = angajatRepository.findByNumeAndPrenume(nume, prenume);
        if (angajat.isEmpty()) {
            throw new AngajatFullNameNotFoundException();
        }
        return angajat.stream().map(AngajatMapper::toDto).toList();
    }


}
