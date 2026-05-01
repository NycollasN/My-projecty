package nico.School.Entity;

import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "tb_reflection")
public class ReflexaoDaVida implements Serializable {
    @Serial
    private static final long serialVersionUID = 5613706806045666641L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String reflection;
    private String description;
    private String priority; //urgente, auta, media ou baixa
    private String status; // feita ou não feita

    //construtores

    public ReflexaoDaVida(){

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReflection() {
        return reflection;
    }

    public void setReflection(String reflection) {
        this.reflection = reflection;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ReflexaoDaVida that = (ReflexaoDaVida) o;
        return Objects.equals(id, that.id) && Objects.equals(reflection, that.reflection) && Objects.equals(description, that.description) && Objects.equals(priority, that.priority) && Objects.equals(status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reflection, description, priority, status);
    }

    @Override
    public String toString() {
        return "ReflexaoDaVida{" +
                "id=" + id +
                ", reflection='" + reflection + '\'' +
                ", description='" + description + '\'' +
                ", priority='" + priority + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
