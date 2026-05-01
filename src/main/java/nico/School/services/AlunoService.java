package nico.School.services;

import jakarta.persistence.EntityNotFoundException;
import nico.School.Entity.Alunos;
import nico.School.Entity.School;
import nico.School.repositores.AlunosRepositores;
import nico.School.repositores.SchoolRepository;
import nico.School.services.Exception.DataBaseException;
import nico.School.services.Exception.ResourceNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    @Autowired
    private AlunosRepositores alunoRepository;

    @Autowired
    private SchoolRepository schoolRepository;

    public List<Alunos> findAll() {
        return alunoRepository.findAll();
    }

    public Alunos findById(Long id) {
        Optional<Alunos> obj = alunoRepository.findById(id);
        return obj.get();

    }
//creati
@Transactional
//para criar um membro precisa ter uma escola
public Alunos create(Long schoolId, Alunos aluno) {
    School school = schoolRepository.findById(schoolId)
            .orElseThrow(() -> new ResourceNotFoundException(schoolId));

    aluno.setSchool(school);

    return alunoRepository.save(aluno);
}

    //delete
    @Transactional
    public Alunos update(Long id, Long schoolId, Alunos obj) {
        try {
            Alunos entity = alunoRepository.getReferenceById(id);

            School school = schoolRepository.findById(schoolId)
                    .orElseThrow(() -> new ResourceNotFoundException(schoolId));

            entity.setSchool(school);

            entity.setNome(obj.getNome());
            entity.setRole(obj.getRole());
            entity.setProva(obj.getProva());
            entity.setAdAprovado(obj.getAdAprovado());
            entity.setAdReprovado(obj.getAdReprovado());
            entity.setBirthdate(obj.getBirthdate());
            entity.setGender(obj.getGender());
            entity.setAddress(obj.getAddress());
            entity.setState(obj.getState());
            entity.setOccupation(obj.getOccupation());

            return alunoRepository.save(entity);

        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException(id);
        }
    }

    //delete
    @Transactional
    public void  delete(Long id){
        try{
            alunoRepository.deleteById(id);

        }catch (EmptyResultDataAccessException e){
            throw new ResourceNotFoundException(id);
        }catch (DataIntegrityViolationException e){
            throw new DataBaseException(e.getMessage());
        }
    }



  }