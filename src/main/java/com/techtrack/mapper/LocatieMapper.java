package com.techtrack.mapper;

import com.techtrack.dtos.LocationRequest;
import com.techtrack.dtos.LocationResponse;
import com.techtrack.entity.Locatie;


public class LocatieMapper {
  public static LocationResponse toDto(Locatie location) {
      return LocationResponse.builder()
              .etaj(location.getEtaj())
              .cladire(location.getCladire())
              .denumire(location.getDenumire())
              .departament(location.getDepartament())
              .build();
  }

    public static Locatie toEntity(LocationRequest location) {
        return Locatie.builder()
                .etaj(location.getEtaj())
                .cladire(location.getCladire())
                .denumire(location.getDenumire())
                .departament(location.getDepartament())
                .build();
    }

}
