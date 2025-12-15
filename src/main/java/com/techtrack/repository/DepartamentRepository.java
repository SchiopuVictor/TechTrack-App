package com.techtrack.repository;

import com.techtrack.entity.Departament;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartamentRepository extends JpaRepository<Departament,Long> {

    List<Departament> findByDenumire(String denumire);
}
