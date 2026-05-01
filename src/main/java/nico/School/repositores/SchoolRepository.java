package nico.School.repositores;

import nico.School.Entity.School;
import org.springframework.data.jpa.repository.JpaRepository;
//jpa: listar, update, inserte, delete, e etc
public interface SchoolRepository extends JpaRepository<School, Long> {


}
