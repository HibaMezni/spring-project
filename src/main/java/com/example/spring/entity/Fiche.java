package com.example.spring.entity;

import jakarta.persistence.*;

import java.util.Date;
import java.util.Set;

@Entity
public class Fiche {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer idFiche;

    @ManyToOne
    User user;

}
