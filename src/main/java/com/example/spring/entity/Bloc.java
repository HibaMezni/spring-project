package com.example.spring.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;


@Entity
@Getter
@Setter
public class Bloc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idBloc;
    private String nomBloc ;
    private Long capaciteBloc;


    @OneToMany(mappedBy = "blocs")
    Set<Chambre>chambres;

    @ManyToOne
    Foyer foyers;
}
