package nico.School.services;

import jakarta.transaction.Transactional;
import nico.School.Entity.StudyDoAluno;
import nico.School.repositores.StudyRepository;
import nico.School.services.Exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudyService {

    @Autowired
    private StudyRepository studyRepository;

    // buscar tudo
    public List<StudyDoAluno> findAll(){
        return studyRepository.findAll();
    }

    // buscar por id
    public StudyDoAluno findById(Long id){
        return studyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
    }

    // inserir
    @Transactional
    public StudyDoAluno insert(StudyDoAluno studyDoAluno){
        return studyRepository.save(studyDoAluno);
    }

    // atualizar
    @Transactional
    public StudyDoAluno update(Long id, StudyDoAluno studyDoAluno){
        StudyDoAluno existingStudy = studyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        existingStudy.setTheDate(studyDoAluno.getTheDate());
        existingStudy.setSubjetc(studyDoAluno.getSubjetc());
        existingStudy.setDescription(studyDoAluno.getDescription());
        existingStudy.setNotes(studyDoAluno.getNotes());

        return studyRepository.save(existingStudy);
    }

    // deletar
    @Transactional
    public void delete(Long id){
        StudyDoAluno studyDoAluno = studyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        studyRepository.delete(studyDoAluno);
    }
}