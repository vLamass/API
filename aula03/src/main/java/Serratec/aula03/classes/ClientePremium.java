package Serratec.aula03.classes;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table
public class ClientePremium extends Cliente {

    @NotNull
    private Double limiteCredito;

    @NotBlank
    private String nivelFidelidade;

    public ClientePremium(){

    }

    
    public ClientePremium(Long id, String nome, String cpf, String email, LocalDate dataNascimento,
            @NotNull Double limiteCredito, @NotBlank String nivelFidelidade) {
        super(id, nome, cpf, email, dataNascimento);
        this.limiteCredito = limiteCredito;
        this.nivelFidelidade = nivelFidelidade;
    }



    public ClientePremium(@NotNull Double limiteCredito, @NotBlank String nivelFidelidade) {
        this.limiteCredito = limiteCredito;
        this.nivelFidelidade = nivelFidelidade;
    }


    public Double getLimiteCredito() {
        return limiteCredito;
    }
    public void setLimiteCredito(Double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }

    public String getNivelFidelidade() {
        return nivelFidelidade;
    }

    public void setNivelFidelidade(String nivelFidelidade) {
        this.nivelFidelidade = nivelFidelidade;
    }
}