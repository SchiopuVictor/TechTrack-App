package com.techtrack.services;

import com.techtrack.dtos.LocationDto;
import com.techtrack.dtos.UpdateLocationDto;
import com.techtrack.entity.Locatie;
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
    public LocationDto createLocation( LocationDto request){
        Locatie lcoation = LocatieMapper.toEntity(request);
        locationRepository.save(lcoation);
        return LocatieMapper.toDto(lcoation);
    }

    @Transactional
    public LocationDto updateLocation(UpdateLocationDto request, Long id){
        Locatie locatie = locationRepository.findById(id).orElseThrow(
                LocationNotFoundException::new);

        locatie.setDenumire(request.getDenumire());
        locatie.setEtaj(request.getEtaj());
        locatie.setCladire(request.getCladire());
        locatie.setDepartament(request.getDepartament());
        locationRepository.save(locatie);
        return LocatieMapper.toDto(locatie);
    }

    @Transactional
    public void deleteLocation( Long id){
        Locatie location = locationRepository.findById(id).orElseThrow(
                LocationNotFoundException::new);
        locationRepository.delete(location);
    }

    public LocationDto getLocation( Long id){
        Locatie location = locationRepository.findById(id).orElseThrow(
                LocationNotFoundException::new);
        return LocatieMapper.toDto(location);
    }

}
