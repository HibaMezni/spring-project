package com.example.spring.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Set;

@Entity
@Table(name = "t_user")
@Getter
@Setter
@EqualsAndHashCode
@ToString
@AllArgsConstructor
@RequiredArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idUser;
    String nom;
    String prenom;

    @Column(length = 8, unique = true)
    long cin;

    @Enumerated(EnumType.STRING)
    TypeUser type;
    @OneToOne
    DetailUser detailUser;

    @OneToMany(mappedBy = "user")
    Set <Fiche> fiche;


}

