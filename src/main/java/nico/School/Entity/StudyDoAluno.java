package nico.School.Entity;

import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "tb_study")
public class StudyDoAluno implements Serializable {
// gerar automaticamente no banco de dados  nosso id
    @Serial
    private static final long serialVersionUID = -6351634206237903113L;

    @Id
    // gerar o valor do id no nosso banco de dados
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private LocalDate theDate;
    private String subjetc; //assunto
    private String Description;
    private String notes; //obsevações

    public StudyDoAluno(){

    }
//meus construtores
    public StudyDoAluno(Long id, LocalDate theDate, String subjetc, String description, String notes) {
        this.id = id;
        this.theDate = theDate;
        this.subjetc = subjetc;
        Description = description;
        this.notes = notes;
    }


   // geter e seter


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getTheDate() {
        return theDate;
    }

    public void setTheDate(LocalDate theDate) {
        this.theDate = theDate;
    }

    public String getSubjetc() {
        return subjetc;
    }

    public void setSubjetc(String subjetc) {
        this.subjetc = subjetc;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        StudyDoAluno that = (StudyDoAluno) o;
        return Objects.equals(id, that.id) && Objects.equals(theDate, that.theDate) && Objects.equals(subjetc, that.subjetc) && Objects.equals(Description, that.Description) && Objects.equals(notes, that.notes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, theDate, subjetc, Description, notes);
    }

    @Override
    public String toString() {
        return "StudyDoAluno{" +
                "id=" + id +
                ", theDate=" + theDate +
                ", subjetc='" + subjetc + '\'' +
                ", Description='" + Description + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }
}
