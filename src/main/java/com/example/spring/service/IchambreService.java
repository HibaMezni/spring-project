package com.example.spring.service;

import com.example.spring.entity.Chambre;

import java.util.List;

public interface IchambreService {

    public List<Chambre> getChambreParNomUniversite(String nomUniversite);
}



