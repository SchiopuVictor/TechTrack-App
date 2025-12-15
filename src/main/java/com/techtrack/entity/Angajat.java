package com.techtrack.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "angajat", schema = "techtrack")
public class Angajat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "nume")
    private String nume;

    @Column(name = "prenume")
    private String prenume;

    @Enumerated(EnumType.STRING)
    @Column(name = "functie")
    private Functie functie;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "token")
    private String token;

    @ManyToOne
    @JoinColumn(name = "departament_Id")
    private Departament departament;

    @OneToMany
    @JoinColumn(name = "angajat_responsabil_id")
    private Set<Echipament> echipaments = new LinkedHashSet<>();

    @OneToMany
    @JoinColumn(name = "efectuat_de")
    private Set<Transfer> transfers = new LinkedHashSet<>();

}