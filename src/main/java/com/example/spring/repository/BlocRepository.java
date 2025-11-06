package com.example.spring.repository;

import com.example.spring.entity.Bloc;
import com.example.spring.entity.Foyer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlocRepository extends JpaRepository<Bloc, Long> {

    Bloc findByNomBloc(String nomBloc);
    List<Bloc> findBlocByFoyersNomFoyer (String nom);

}
