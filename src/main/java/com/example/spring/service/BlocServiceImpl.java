package com.example.spring.service;

import com.example.spring.DTO.blocDTO;
import com.example.spring.entity.Bloc;
import com.example.spring.entity.Foyer;
import com.example.spring.repository.BlocRepository;
import com.example.spring.repository.FoyerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class BlocServiceImpl implements IBlocService{
    BlocRepository blocRepository;
    FoyerRepository foyerRepository;

    public BlocServiceImpl(BlocRepository blocRepository, FoyerRepository foyerRepository) {
        this.blocRepository = blocRepository; this.foyerRepository=foyerRepository;
    }
   @Override
   public Bloc addBloc (Bloc bloc){
        return  this.blocRepository.save(bloc);
   }
    @Override
    public void deleteBloc (Long idBloc){
        blocRepository.deleteById(idBloc);
    }
    @Override
    public void deleteAllBloc() {
    }
    @Override
    public void deleteByBloc(Bloc bloc) {
    }
    @Override
    public List<Bloc> allBloc() {
        return blocRepository.findAll();
    }

    @Override
    public Bloc updateBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public Bloc findBlocById(Long idBloc) {
        return blocRepository.findById(idBloc).orElse(null);
    }

    @Override
    public Bloc updateById(Bloc bloc, Long idBloc) {
        return null;
    }

    @Override
    public Bloc updateBloc(String nomBloc, Long capacite) {
        Bloc bloc =null;
        bloc = blocRepository.findByNomBloc(nomBloc);
        bloc.setCapaciteBloc(capacite);
        return blocRepository.save(bloc);
    }
    @Override
    public void deleteBlocByFoyerName(String nomFoyer) {
        //1ere etape data fetch
        List<Bloc> blocs=blocRepository.findBlocByFoyersNomFoyer(nomFoyer);
        //2eme l'action
       blocRepository.deleteAll(blocs);

    }
    @Override
    public void assignBlocToFoyer(String nomBloc, String nomFoyer) {
        Bloc bloc=blocRepository.findByNomBloc(nomBloc);
        Foyer foyer= foyerRepository.findByNomFoyer(nomFoyer);
        bloc.setFoyers(foyer);
        blocRepository.save(bloc);

    }
    @Override
    public blocDTO getDetailsBloc (long id){
        Bloc detail = blocRepository.findById(id).orElseThrow(() -> new RuntimeException("Detail du projet"));
        return convertToDto(detail);
    }
    private blocDTO  convertToDto(Bloc detail){
        blocDTO dto = new blocDTO ();
        dto.setCapacite(detail.getCapaciteBloc());
        return dto;
    }

}

