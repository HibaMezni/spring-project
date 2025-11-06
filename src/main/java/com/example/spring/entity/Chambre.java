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
public class Chambre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long idReservation;
    private Long numChambre ;
    private TypeChambre typeC;

    @OneToMany
    Set <Reservation> reservations;

    @ManyToOne
    Bloc blocs;


}
