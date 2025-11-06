package com.example.spring.entity;

import jakarta.persistence.*;

@Entity
public class DetailUser {
    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer idDetail;
    @OneToOne (mappedBy = "detailUser")
    User user;
}
