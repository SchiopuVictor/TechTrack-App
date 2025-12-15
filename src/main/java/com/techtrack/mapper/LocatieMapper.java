package com.techtrack.mapper;

import com.techtrack.dtos.LocationDto;
import com.techtrack.entity.Locatie;


public class LocatieMapper {
  public static LocationDto toDto(Locatie location) {
      return LocationDto.builder()
              .etaj(location.getEtaj())
              .cladire(location.getCladire())
              .denumire(location.getDenumire())
              .departament(location.getDepartament())
              .build();
  }

    public static Locatie toEntity(LocationDto location) {
        return Locatie.builder()
                .etaj(location.getEtaj())
                .cladire(location.getCladire())
                .denumire(location.getDenumire())
                .departament(location.getDepartament())
                .build();
    }

}
