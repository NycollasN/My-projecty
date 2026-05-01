package nico.School.services;

import nico.School.Entity.ReflexaoDaVida;
import nico.School.Entity.StudyDoAluno;
import nico.School.repositores.ReflexaoRepository;
import nico.School.services.Exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReflexaoService {
    @Autowired
    private ReflexaoRepository reflexaoRepository;

    // buscar tudo
    public List<ReflexaoDaVida> findByAll(){
        return reflexaoRepository.findAll();
    }

    //buscar por id

    public ReflexaoDaVida findById(Long id){
        return reflexaoRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException(id));

    }

    // meu metodo insert
@Transactional
    public ReflexaoDaVida insert(ReflexaoDaVida reflexaoDaVida){
        return reflexaoRepository.save(reflexaoDaVida);
    }

    //update
@Transactional
    public ReflexaoDaVida update(Long id, ReflexaoDaVida reflexaoDaVida){
        ReflexaoDaVida reflexaoDaVida1 = reflexaoRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException(id));
        reflexaoDaVida1.setDescription(reflexaoDaVida.getDescription());
       reflexaoDaVida1.setReflection(reflexaoDaVida1.getReflection());
       reflexaoDaVida1.setPriority(reflexaoDaVida1.getPriority());
       reflexaoDaVida1.setStatus(reflexaoDaVida1.getStatus());

        return reflexaoRepository.save(reflexaoDaVida1);

    }

    //meu metodo delet
@Transactional
    public void delet(Long id){
        ReflexaoDaVida reflexaoDaVida = reflexaoRepository.findById(id).
                orElseThrow(()-> new ResourceNotFoundException(id));

        reflexaoRepository.delete(reflexaoDaVida);
    }

}
