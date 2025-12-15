package com.techtrack.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "mentenanta", schema = "techtrack")
public class Mentenanta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "echipament_id")
    private Echipament echipament;

    @Column(name = "descriere_problema")
    private String descriereProblema;

    @Column(name = "data_trimitere")
    private LocalDate dataTrimitere;

    @Column(name = "data_revenire")
    private LocalDate dataRevenire;

    @Column(name = "cost")
    private double cost;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

}