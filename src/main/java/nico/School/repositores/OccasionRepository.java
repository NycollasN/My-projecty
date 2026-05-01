package nico.School.repositores;

import com.fasterxml.jackson.annotation.JacksonAnnotation;
import nico.School.Entity.Occasion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OccasionRepository  extends JpaRepository<Occasion, Long> {
}
