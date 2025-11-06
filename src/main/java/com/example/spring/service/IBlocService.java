package com.example.spring.service;

import com.example.spring.DTO.blocDTO;
import com.example.spring.entity.Bloc;

import java.util.List;

public interface IBlocService {
    Bloc addBloc(Bloc bloc);
    void deleteBloc(Long idBloc);
    void deleteAllBloc();
    void deleteByBloc(Bloc bloc);
    List<Bloc> allBloc();
    Bloc updateBloc(Bloc bloc);
    Bloc findBlocById(Long idBloc);
    Bloc updateById(Bloc bloc, Long idBloc);
    Bloc updateBloc(String nomBloc, Long capacite);
    void deleteBlocByFoyerName(String nomFoyer);
    void assignBlocToFoyer (String nomBloc, String nomFoyer);
    blocDTO getDetailsBloc (long id);
}
