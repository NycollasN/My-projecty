package nico.School.services;

import nico.School.Entity.Finacial;
import nico.School.repositores.FinancialRepository;
import nico.School.services.Exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FinancialService {
    @Autowired
    private FinancialRepository financialRepository;

    // fazer meu metodo de todos os isds

    public List<Finacial> findAll(){
        return financialRepository.findAll();
    }

    //buscar por id

    public Finacial findById(Long id){
      return financialRepository.findById(id).orElseThrow(()->new
                ResourceNotFoundException(id));


    }

    //insert
@Transactional
    public Finacial iinsert(Finacial finacial){
        return financialRepository.save(finacial);

    }

    //update
@Transactional
    public Finacial update (Long id, Finacial finacial){
        Finacial finacial1 = financialRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException(id));

        finacial1.setAmount(finacial.getAmount());
        finacial1.setDescription(finacial.getDescription());
        finacial1.setType(finacial.getType());
        finacial1.setTheDate(finacial.getTheDate());
        finacial1.setPaymentMethod(finacial.getPaymentMethod());

        return financialRepository.save(finacial);

    }

    //delete
@Transactional
    public void delete(Long id ){
        Finacial finacial = financialRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException(id));

        financialRepository.delete(finacial);

    }
}
