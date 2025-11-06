package com.example.spring.controller;
import com.example.spring.DTO.blocDTO;
import com.example.spring.entity.Bloc;
import com.example.spring.service.IBlocService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class BlocController {
    IBlocService blocService;

    public BlocController(IBlocService blocService){
        this.blocService = blocService;
    }

    @PostMapping(path="/bloc")
    Bloc addBloc (@RequestBody Bloc bloc){
        return this.blocService.addBloc(bloc);
    }

    @DeleteMapping(path="/delete/{idBloc}")
       void deleteBloc(@PathVariable long idBloc){
           blocService.deleteBloc(idBloc);
        }

    @GetMapping(path = "/allBloc")
    public List<Bloc> allBloc(){
        return blocService.allBloc();
    }

    @GetMapping(path = "/bloc/{idBloc}")
    public Bloc findBlocById(@PathVariable Long idBloc){
        return blocService.findBlocById(idBloc);
    }

    @PutMapping(path = "/bloc")
    public Bloc updateBloc(@RequestBody Bloc bloc){
        return blocService.updateBloc(bloc);
    }

    @PatchMapping(path = "/bloc/{nomBloc}/{capacite}")
    public Bloc patchBloc(@PathVariable("nomBloc")String nomBloc,@PathVariable("capacite")Long capacite){
        return blocService.updateBloc(nomBloc,capacite);
    }
     //exposer la methode
    @DeleteMapping(path = "/blocs-foyer/{nomFoyer}")
    void deleteBlocByFoyerName (@PathVariable("nomFoyer")String nomFoyer){
        blocService.deleteBlocByFoyerName(nomFoyer);
    }

    @PutMapping (path ="/bloc-foyer/{nomBloc}/{nomfoyer}")
    void assignBlocToFoyer (@PathVariable("nombloc")String nomBloc,@PathVariable("nomfoyer")String nomFoyer)
    {blocService.assignBlocToFoyer(nomBloc,nomFoyer);
    }

    @GetMapping(path ="/{id}/details")
    blocDTO getDetails(@PathVariable Long id){
         return blocService.getDetailsBloc(id);
    }

    
}
