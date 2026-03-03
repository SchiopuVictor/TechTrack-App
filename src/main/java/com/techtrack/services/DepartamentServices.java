package com.techtrack.services;

import com.techtrack.dtos.DepartamentRequest;
import com.techtrack.dtos.DepartamentResponse;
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

    public Departament getDepartament(Long id)
    {
        return departamentRepository.findById(id)
                .orElseThrow(DepartmentNotFoundException::new);
    }

    @Transactional
    public Departament createDepartament(DepartamentRequest request)
    {
        Departament deptEntity = DepartamentMapper.toEntity(request);
        return departamentRepository.save(deptEntity);
    }
    @Transactional
    public Departament updateDepartament(DepartamentResponse request, Long id)
    {
        Departament departament = departamentRepository
                .findById(id)
                .orElseThrow(DepartmentNotFoundException::new);

        departament.setDescriere(request.getDescriere());
        departament.setDenumire(request.getDenumire());
        return departamentRepository.save(departament);
    }

    @Transactional
    public void deleteDepartament(Long id)
    {
        Departament departament = departamentRepository
                .findById(id)
                .orElseThrow(DepartmentNotFoundException::new);
        departamentRepository.delete(departament);
    }

    public List<Departament> getDepartamentByDenumire(String denumire)
    {
        List<Departament> denumireDto = departamentRepository
                .findByDenumire(denumire);

        if (denumireDto.isEmpty())
        {
            throw new DepartamentNameNotFoundException();
        }

        return denumireDto;
    }
}
