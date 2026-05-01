package nico.School.Entity;

import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "tb_finacial")
public class Finacial implements Serializable {
    @Serial
    private static final long serialVersionUID = -2023217323514976765L;

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)

    private Long id;
    private String type; //entrada i saida
    private BigDecimal amount; //valor
    private LocalDate theDate; //data
    private  String paymentMethod; //cartão , pix
    private String description;


    //meus construtores

public Finacial(){

}
    public Finacial(Long id, String type, BigDecimal amount, LocalDate theDate, String paymentMethod, String description) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.theDate = theDate;
        this.paymentMethod = paymentMethod;
        this.description = description;
    }
//meus getter and setter
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getTheDate() {
        return theDate;
    }

    public void setTheDate(LocalDate theDate) {
        this.theDate = theDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Finacial finacial = (Finacial) o;
        return Objects.equals(id, finacial.id) && Objects.equals(type, finacial.type) && Objects.equals(amount, finacial.amount) && Objects.equals(theDate, finacial.theDate) && Objects.equals(paymentMethod, finacial.paymentMethod) && Objects.equals(description, finacial.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, type, amount, theDate, paymentMethod, description);
    }

    @Override
    public String toString() {
        return "Finacial{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", amount=" + amount +
                ", theDate=" + theDate +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
