package Serratec.aula03.classes;


import java.time.LocalDate;

import org.hibernate.validator.constraints.br.CPF;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;



@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "cliente")
public class Cliente {

@Embedded
private DocumentoCliente documentoCliente;
@Embedded
private PessoaBase pessoaBase;


@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
@Column(name = "id_cliente")
private Long id;

@Size(max = 60, message = "O nome deve ter no máximo 60 caracteres")
@Column(name ="nome", nullable = false, length = 60)
private String nome;

@CPF(message = "CPF inválido — informe 11 dígitos numéricos")
@Column(name = "cpf", nullable = false, unique = true, length = 11)
private String cpf;

@Email(message = "Formato de e-mail inválido")
@Column(name = "email", nullable = false, length = 50)
private String email;

@Column(name = "data_nascimento", nullable = false)
private LocalDate dataNascimento;

public Cliente() {
}

public Cliente(Long id, String nome, String cpf, String email, LocalDate dataNascimento) {
    this.id = id;
    this.nome = nome;
    this.cpf = cpf;
    this.email = email;
    this.dataNascimento = dataNascimento;
}

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getNome() {
    return nome;
}

public void setNome(String nome) {
    this.nome = nome;
}

public String getCpf() {
    return cpf;
}

public void setCpf(String cpf) {
    this.cpf = cpf;
}

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}

public LocalDate getDataNascimento() {
    return dataNascimento;
}

public void setDataNascimento(LocalDate dataNascimento) {
    this.dataNascimento = dataNascimento;
}

}
