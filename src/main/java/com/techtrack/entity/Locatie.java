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
@Table(name = "locatie", schema = "techtrack")
public class Locatie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "denumire")
    private String denumire;

    @Column(name = "cladire")
    private String cladire;

    @Column(name = "etaj")
    private Byte etaj;

    @Column(name = "departament")
    private String departament;

    @OneToMany
    @JoinColumn(name = "locatie_Id")
    private Set<Echipament> echipaments = new LinkedHashSet<>();

}