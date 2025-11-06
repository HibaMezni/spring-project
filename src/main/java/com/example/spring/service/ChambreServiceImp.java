package com.example.spring.service;


import com.example.spring.entity.Chambre;
import com.example.spring.repository.ChambreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChambreServiceImp implements IchambreService{

    ChambreRepository chambreRepository;

    public ChambreServiceImp(ChambreRepository chambreRepository){
        this.chambreRepository = chambreRepository;
    }

    @Override
    public List<Chambre> getChambreParNomUniversite(String nomUniversite) {
        return chambreRepository.getChambreParNomUniversite(nomUniversite);
    }
}
