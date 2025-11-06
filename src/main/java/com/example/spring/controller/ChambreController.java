package com.example.spring.controller;

import com.example.spring.entity.Chambre;
import com.example.spring.service.IchambreService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController

public class ChambreController {

    IchambreService ichambreService;

    public ChambreController(IchambreService ichambreService) {
        this.ichambreService = ichambreService;
    }

    @GetMapping("/ChambreUniversite/{nomUniversite}")
    public List<Chambre> getChambreParNomUniversite (@PathVariable("nomUniversite")String nomUniversite){
      return ichambreService.getChambreParNomUniversite(nomUniversite);
    }

}
