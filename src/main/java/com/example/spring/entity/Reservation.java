package com.example.spring.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)

    String idReservation;
    LocalDate anneeUniv ;
    String prenomEt;
    Boolean estValide;

    @ManyToMany (mappedBy = "reservations")
    Set<Etudiant> etudiants;

}
