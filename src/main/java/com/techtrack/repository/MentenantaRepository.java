package com.techtrack.repository;

import com.techtrack.entity.Mentenanta;
import com.techtrack.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface MentenantaRepository extends JpaRepository<Mentenanta,Long> {

    List<Mentenanta> findByStatus(Status status);
}
