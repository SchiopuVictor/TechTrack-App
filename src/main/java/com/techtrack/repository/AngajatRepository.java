package com.techtrack.repository;

import com.techtrack.entity.Angajat;
import com.techtrack.entity.Functie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Optional;

@Repository
public interface AngajatRepository extends JpaRepository<Angajat, Long> {
    @Query("SELECT a FROM Angajat a WHERE a.functie = :functie")
    List<Angajat> findByFunctie(@Param("functie") Functie functie);
    @Query("SELECT a FROM Angajat a WHERE a.nume =:nume")
    List<Angajat> findByNume(@Param("nume") String nume);
    List<Angajat>findByNumeAndPrenume(String nume, String prenume);
    
    Optional<Angajat> findByEmail(String email);
}

