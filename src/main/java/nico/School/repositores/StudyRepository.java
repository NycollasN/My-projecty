package nico.School.repositores;

import nico.School.Entity.StudyDoAluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudyRepository extends JpaRepository<StudyDoAluno, Long> {
}
