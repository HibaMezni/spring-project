package com.example.spring.repository;


import com.example.spring.entity.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre,Long> {
    //@Modifying
    @Query("select c from Chambre c join c.blocs b join b.foyers f join f.universites u where u.nomUniv = :nom")
    List<Chambre> getChambreParNomUniversite(@Param("nom") String nomUniversite);


}
