package com.techtrack.services;

import com.techtrack.dtos.DepartamentDto;
import com.techtrack.dtos.UpdateDepartamentDto;
import com.techtrack.entity.Departament;
import com.techtrack.exception.DepartamentNameNotFoundException;
import com.techtrack.exception.DepartmentNotFoundException;
import com.techtrack.mapper.DepartamentMapper;
import com.techtrack.repository.DepartamentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartamentServices {
    private final DepartamentRepository departamentRepository;

    public DepartamentDto getDepartament(Long id) {
        Departament departament = departamentRepository.findById(id).orElseThrow(
                DepartmentNotFoundException::new);
        return DepartamentMapper.toDto(departament);
    }

    @Transactional
    public DepartamentDto createDepartament(DepartamentDto request) {
        Departament deptEntity = DepartamentMapper.toEntity(request);
        departamentRepository.save(deptEntity);
        return DepartamentMapper.toDto(deptEntity);
    }
    @Transactional
    public DepartamentDto updateDepartament(UpdateDepartamentDto request, Long id) {
        Departament departament = departamentRepository.findById(id).orElseThrow(
                DepartmentNotFoundException::new);
        departament.setDescriere(request.getDescriere());
        departament.setDenumire(request.getDenumire());
        departamentRepository.save(departament);
        return DepartamentMapper.toDto(departament);
    }
    @Transactional
    public void deleteDepartament(Long id) {
        Departament departament = departamentRepository.findById(id).orElseThrow(
                DepartmentNotFoundException::new);
        departamentRepository.delete(departament);
    }

    public List<DepartamentDto> getDepartamentByDenumire(String denumire) {
        List<Departament> denumireDto = departamentRepository.findByDenumire(denumire);
        if (denumireDto.isEmpty()) {
            throw new DepartamentNameNotFoundException();
        }
        return denumireDto.stream().map(DepartamentMapper::toDto).toList();
    }
}
