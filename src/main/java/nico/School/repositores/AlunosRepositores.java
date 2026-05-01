package nico.School.repositores;

import nico.School.Entity.Alunos;
import org.springframework.data.jpa.repository.JpaRepository;
//jpa repositore serve para da os insert, delete, e vrau
public interface AlunosRepositores extends JpaRepository<Alunos,Long> {
}
