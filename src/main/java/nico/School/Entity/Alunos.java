package nico.School.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

//import javax.swing.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "tb_alunos")
public class Alunos implements Serializable {
    @Serial
    private static final long serialVersionUID = 5633241536091141085L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    //atributos
    private Long id;
    private String status;
    private String role;
    private LocalDate prova;
    private String AdAprovado;
    private String AdReprovado;
    private String nome;
    private String gender;
    private LocalDate birthdate;
    private String address;
    private String state;
    private String occupation;

    //fazendo as relações entre um e outro
   // dessa vez é diferente  pois agora é muitospara um por isso mudou a anotaçã manytoone e dentro deo parenteses fetch

    @ManyToOne (fetch = FetchType.EAGER)

    @JoinColumn(name ="school_id")
    private School school;
// construtores
    public Alunos(){

    }

    public Alunos(Long id, String status, String role, LocalDate prova, String adAprovado, String adReprovado, String nome, String gender, LocalDate birthdate, String address, String state, String occupation) {

        this.id = id;
        this.status = status;
        this.role = role;
        this.prova = prova;
        AdAprovado = adAprovado;
        AdReprovado = adReprovado;
        this.nome = nome;
        this.gender = gender;
        this.birthdate = birthdate;
        this.address = address;
        this.state = state;
        this.occupation = occupation;

    }

    public Long getId() {
        return id;
    }



    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public LocalDate getProva() {
        return prova;
    }

    public void setProva(LocalDate prova) {
        this.prova = prova;
    }

    public String getAdAprovado() {
        return AdAprovado;
    }

    public void setAdAprovado(String adAprovado) {
        AdAprovado = adAprovado;
    }

    public String getAdReprovado() {
        return AdReprovado;
    }

    public void setAdReprovado(String adReprovado) {
        AdReprovado = adReprovado;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public School getSchool() {
        return school;
    }

    public void setSchool(School school) {
        this.school = school;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Alunos alunos = (Alunos) o;
        return Objects.equals(id, alunos.id) && Objects.equals(status, alunos.status) && Objects.equals(role, alunos.role) && Objects.equals(prova, alunos.prova) && Objects.equals(AdAprovado, alunos.AdAprovado) && Objects.equals(AdReprovado, alunos.AdReprovado) && Objects.equals(nome, alunos.nome) && Objects.equals(gender, alunos.gender) && Objects.equals(birthdate, alunos.birthdate) && Objects.equals(address, alunos.address) && Objects.equals(state, alunos.state) && Objects.equals(occupation, alunos.occupation) && Objects.equals(school, alunos.school);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, status, role, prova, AdAprovado, AdReprovado, nome, gender, birthdate, address, state, occupation, school);
    }


    @Override
    public String toString() {
        return "Alunos{" +
                "id=" + id +
                ", status='" + status + '\'' +
                ", role='" + role + '\'' +
                ", prova=" + prova +
                ", AdAprovado='" + AdAprovado + '\'' +
                ", AdReprovado=" + AdReprovado +
                ", nome='" + nome + '\'' +
                ", gender='" + gender + '\'' +
                ", birthdate=" + birthdate +
                ", address='" + address + '\'' +
                ", state='" + state + '\'' +
                ", occupation='" + occupation + '\'' +
                ", schoolId=" + (school != null ? school.getId() : null) +
                '}';
    }
}
