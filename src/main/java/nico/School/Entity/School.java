package nico.School.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

//transformando em entidade
@Entity
//tabela do banco de dados
@Table(name = "tb_School")
public class School implements Serializable {
    //transferenci de bytes bela rede/ significa que  o proprio banco de dados cria para a gente as tabelas
    @Serial
    private static final long serialVersionUID = -1413384565477784949L;
//por id
@Id
//gera o identificador/ gera os id no banco de dados
@GeneratedValue(strategy = GenerationType.IDENTITY)

//atributos da minha class
    private long Id;
private String name;
private String responsible;
private String webSite;
private String type;
private String address;
private String city;
private  String state;
private LocalDate fundationDate;
private String cnpj;
private String phone;
// parte dos relacionamentos
    // uma escola tem varios membros e um membro pertence a uma escola
@OneToMany(mappedBy = "school")

    //esconde a senha
    @JsonIgnore
    private List<Alunos> alunos = new ArrayList<>();

   // contrutor

    public School(){

    }

    public School(String phone, long id, String name, String responsible, String webSite, String type, String address,
                  String city, String state, LocalDate fundationDate, String cnpj) {
        this.phone = phone;
        Id = id;
        this.name = name;
        this.responsible = responsible;
        this.webSite = webSite;
        this.type = type;
        this.address = address;
        this.city = city;
        this.state = state;
        this.fundationDate = fundationDate;
        this.cnpj = cnpj;

    }

    //geters e setter


    public long getId() {
        return Id;
    }

    public void setId(long id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getResponsible() {
        return responsible;
    }

    public void setResponsible(String responsible) {
        this.responsible = responsible;
    }

    public String getWebSite() {
        return webSite;
    }

    public void setWebSite(String webSite) {
        this.webSite = webSite;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public LocalDate getFundationDate() {
        return fundationDate;
    }

    public void setFundationDate(LocalDate fundationDate) {
        this.fundationDate = fundationDate;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<Alunos> getAlunos() {
        return alunos;
    }

    //este sete vai ser diferenciasdo/ vai ser um metodo que vai fazer tanto introduzir na nossa lista de alunos quaanto  associar a escola
    public void addAlunos(Alunos aluno){
        alunos.add(aluno);
        aluno.setSchool(this);

    }

    // remouve alunos

    public void remouveAluos(Alunos aluno){
        alunos.remove(aluno);
        aluno.setSchool(null);

    }

    //equils e hast


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        School school = (School) o;
        return Id == school.Id && Objects.equals(name, school.name) && Objects.equals(responsible, school.responsible)
                && Objects.equals(webSite, school.webSite) && Objects.equals(type, school.type) && Objects.equals(address, school.address)
                && Objects.equals(city, school.city) && Objects.equals(state, school.state) && Objects.equals(fundationDate, school.fundationDate)
                && Objects.equals(cnpj, school.cnpj) && Objects.equals(phone, school.phone) && Objects.equals(alunos, school.alunos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Id, name, responsible, webSite, type, address, city, state, fundationDate, cnpj, phone, alunos);
    }

    @Override
    public String toString() {
        return "School{" +
                "Id=" + Id +
                ", name='" + name + '\'' +
                ", responsible='" + responsible + '\'' +
                ", webSite='" + webSite + '\'' +
                ", type='" + type + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", fundationDate=" + fundationDate +
                ", cnpj='" + cnpj + '\'' +
                ", phone='" + phone + '\'' +
                ", alunos=" + alunos.size() +
                '}';
    }
}
