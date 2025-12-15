create table Departament
(
    id        bigint auto_increment
        primary key,
    denumire  varchar(255) not null,
    descriere varchar(255) not null
);

CREATE TABLE Locatie
(
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    denumire    VARCHAR(255) NOT NULL,
    cladire     VARCHAR(255) NOT NULL,
    etaj        TINYINT      NOT NULL,
    departament VARCHAR(255) NOT NULL
);
create table Angajat
(
    id            bigint auto_increment
        primary key,
    nume          varchar(255) not null,
    prenume       varchar(255) not null,
    functie       varchar(255) not null,
    email         varchar(255) not null,
    departament_id bigint       not null,
    constraint Angajat_Departament_id_fk
        foreign key (departament_id) references Departament (id)
);

create table Echipament
(
    id                   BIGINT auto_increment
        primary key,
    denumire             varchar(255)   not null,
    tip                  varchar(255)   not null,
    model                varchar(255)   not null,
    data_achizitie       DATE      not null,
    stare                varchar(255)   not null,
    valoare              decimal(10, 2) not null,
    locatieId            bigint         not null,
    angajat_responsabil_id bigint         not null,
    constraint Echipament_Angajat_id_fk
        foreign key (angajat_responsabil_id) references Angajat (id),
    constraint Echipament_Locatie_id_fk
        foreign key (locatieId) references Locatie (id)
);


create table Mentenanta
(
    id                bigint auto_increment
        primary key,
    echipament_id      bigint         not null,
    descriere_problema varchar(255)   not null,
    data_trimitere     date      not null,
    data_revenire      date      not null,
    cost              decimal(10, 2) not null,
    status            varchar(255)   not null,
    constraint Mentenanta_Echipament_id_fk
        foreign key (echipament_id) references Echipament (id)
);

create table Transfer
(
    id           bigint auto_increment
        primary key,
    echipament_id bigint       not null,
    locatie_veche varchar(255) not null,
    locatie_noua  varchar(255) not null,
    data_transfer date    not null,
    efectuat_de   bigint       not null,
    constraint Transfer_Angajat_id_fk
        foreign key (efectuat_de) references Angajat (id),
    constraint Transfer_Echipament_id_fk
        foreign key (echipament_id) references Echipament (id)
);



