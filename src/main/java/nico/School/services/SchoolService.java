package nico.School.services;

import jakarta.transaction.Transactional;
import nico.School.Entity.Alunos;
import nico.School.Entity.School;
import nico.School.repositores.SchoolRepository;
import nico.School.services.Exception.ResourceNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchoolService {

    @Autowired
    private SchoolRepository schoolRepository;





    // buscar todas as escolas
    public List<School> findAll() {
        return schoolRepository.findAll();
    }

    // buscar escola por ID
    public School findById(Long id) {
        return schoolRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
    }

    // buscar alunos de uma escola
    public List<Alunos> findAllAlunosBySchoolId(Long schoolId) {
        School school = schoolRepository.findById(schoolId)
                .orElseThrow(() -> new ResourceNotFoundException(schoolId));

        return school.getAlunos();
    }
//nosso metodo delete

    @Transactional
    public void delete(Long id){

        School school = schoolRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException(id));

        // medida de segurança , antes de apagar a escola tem que apagar os alunos
        school.getAlunos().forEach(alunos -> alunos.setSchool(null));

        //finalmente apagar
        schoolRepository.delete(school);
    }

    //nosso metodo para  inserir dados
    @Transactional
    public School insert(School school){
        return schoolRepository.save(school);
    }

    @Transactional
    public School update(Long id, School school){
        School existingSchool = schoolRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException(id));

        existingSchool.setName(school.getName());
        existingSchool.setResponsible(school.getResponsible());
        existingSchool.setWebSite(school.getWebSite());
        existingSchool.setType(school.getType());
        existingSchool.setAddress(school.getAddress());
        existingSchool.setCity(school.getCity());
        existingSchool.setState(school.getState());
        existingSchool.setFundationDate(school.getFundationDate());
        existingSchool.setCnpj(school.getCnpj());
        existingSchool.setPhone(school.getPhone());

        return schoolRepository.save(existingSchool);

    }
}








