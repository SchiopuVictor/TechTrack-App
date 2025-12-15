package com.techtrack.repository;

import com.techtrack.entity.Echipament;
import com.techtrack.entity.Stare;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface EchipamentRepository extends JpaRepository<Echipament, Long> {

    List<Echipament> findByTip(String tip);
    List<Echipament> findByModel(String model);
    List<Echipament> findByStare(Stare stare);
}
