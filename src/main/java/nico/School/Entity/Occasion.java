package nico.School.Entity;

import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

//nossos  eventos
@Entity
@Table(name = "tb_occasion")
public class Occasion implements Serializable {
    //criar os id e colunas ja no nosso banco de dados
    @Serial
    private static final long serialVersionUID = -632474027599300200L;
    //nosso id
    @Id
    //gerar o id no nosso banco de dados
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String neme;
    private String description;
    private String start;
    private String end;

    public Occasion(){

    }

    public Long getId() {
        return id;
    }

    public String getNeme() {
        return neme;
    }

    public void setNeme(String neme) {
        this.neme = neme;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStart() {
        return start;
    }

    public void setStart(String start) {
        this.start = start;
    }

    public String getEnd() {
        return end;
    }

    public void setEnd(String end) {
        this.end = end;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Occasion occasion = (Occasion) o;
        return Objects.equals(id, occasion.id) && Objects.equals(neme, occasion.neme) && Objects.equals(description, occasion.description) && Objects.equals(start, occasion.start) && Objects.equals(end, occasion.end);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, neme, description, start, end);
    }

    @Override
    public String toString() {
        return "Occasion{" +
                "id='" + id + '\'' +
                ", neme='" + neme + '\'' +
                ", description='" + description + '\'' +
                ", start='" + start + '\'' +
                ", end='" + end + '\'' +
                '}';
    }
}
