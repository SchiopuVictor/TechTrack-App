package com.techtrack.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "echipament", schema = "techtrack")
public class Echipament {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "denumire")
    private String denumire;

    @Column(name = "tip")
    private String tip;

    @Column(name = "model")
    private String model;

    @Column(name = "data_achizitie", nullable = false)
    private LocalDate dataAchizitie;

    @Enumerated(EnumType.STRING)
    @Column(name = "stare")
    private Stare stare;

    @Column(name = "valoare")
    private double valoare;

    @ManyToOne
    @JoinColumn(name = "locatie_Id")
    private Locatie locatie;

    @ManyToOne
    @JoinColumn(name = "angajat_responsabil_id")
    private Angajat angajatResponsabil;

}