package com.techtrack.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "departament", schema = "techtrack")
public class Departament {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "denumire")
    private String denumire;

    @Column(name = "descriere")
    private String descriere;

    @OneToMany
    @JoinColumn(name = "departament_Id")
    private Set<Angajat> angajats = new LinkedHashSet<>();

}