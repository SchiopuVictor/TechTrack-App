package com.techtrack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "transfer", schema = "techtrack")
public class Transfer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "echipament_id")
    private Echipament echipament;

    @Column(name = "locatie_veche")
    private String locatieVeche;

    @Column(name = "locatie_noua")
    private String locatieNoua;

    @Column(name = "data_transfer")
    private LocalDate dataTransfer;

    @ManyToOne
    @JoinColumn(name = "efectuat_de")
    private Angajat efectuatDe;

}