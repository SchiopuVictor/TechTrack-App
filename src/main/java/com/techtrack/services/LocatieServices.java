package com.techtrack.services;

import com.techtrack.entity.Locatie;
import com.techtrack.dtos.LocationRequest;
import com.techtrack.exception.LocationNotFoundException;
import com.techtrack.mapper.LocatieMapper;
import com.techtrack.repository.LocatieRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LocatieServices {
    private final LocatieRepository locationRepository;

    @Transactional
    public Locatie createLocation(LocationRequest request){
        return locationRepository.save(LocatieMapper.toEntity(request));
    }

    @Transactional
    public Locatie updateLocation(LocationRequest request, Long id){
        Locatie locatie = locationRepository
                .findById(id)
                .orElseThrow(LocationNotFoundException::new);

        locatie.setDenumire(request.getDenumire());
        locatie.setEtaj(request.getEtaj());
        locatie.setCladire(request.getCladire());
        locatie.setDepartament(request.getDepartament());
        locationRepository.save(locatie);
        return locationRepository.save(locatie);
    }

    @Transactional
    public void deleteLocation(Long id)
    {
        Locatie location = locationRepository
                .findById(id)
                .orElseThrow(LocationNotFoundException::new);
        locationRepository.delete(location);
    }

    public Locatie getLocation(Long id)
    {
        return locationRepository
                .findById(id)
                .orElseThrow(LocationNotFoundException::new);
    }

}
