package nico.School.services;

import nico.School.Entity.Occasion;
import nico.School.repositores.OccasionRepository;
import nico.School.services.Exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OccasionsServices {
    @Autowired
    private OccasionRepository occasionRepository;

    //buscar tudo de uma vez
    public List<Occasion> FinndAll(){
        return occasionRepository.findAll();
    }

    //buscar tudo por id
    public Occasion findById(Long id){
        return occasionRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException(id));

    }

    //fazendo noss insert
    @Transactional
    public Occasion insert(Occasion occasion){
        return occasionRepository.save(occasion);
    }

    //vamos fazer o update
@Transactional
    public Occasion update(Long id, Occasion occasion){
        Occasion occasion1 = occasionRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException(id));

        occasion1.setNeme(occasion1.getNeme());
        occasion1.setDescription(occasion1.getDescription());
        occasion1.setStart(occasion1.getStart());
        occasion1.setEnd(occasion1.getEnd());
         return occasionRepository.save(occasion1);

    }

    //fazendo meu metodo delete
    @Transactional
    public void delete(Long id){
        Occasion occasion = occasionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        occasionRepository.delete(occasion);
    }
}

