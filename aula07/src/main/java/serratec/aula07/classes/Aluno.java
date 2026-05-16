package serratec.aula07.classes;

import java.util.List;

import org.hibernate.validator.constraints.br.CPF;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "alunos")
@Schema(description = "Entidade responsavel por representar um aluno")
public class Aluno {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Schema(description = "ID do aluno")
private Long id;

@NotBlank
@Size(max = 80)
@Column(nullable = false, length = 80)
@Schema(description = "Nome completo do aluno", maxLength = 80)
private String nome;

@Email
@Column(unique = true)
@Schema(description = "E-mail do aluno")
private String email;

@CPF
@Column(length = 11)
@Schema(description = "CPF do aluno", minLength = 11, maxLength = 11)
private String cpf;

@ManyToMany(mappedBy = "alunos")
@Schema(description = "Lista de cursos associados ao aluno")
private List<Curso> cursos;

public Aluno() {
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

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}

public String getCpf() {
    return cpf;
}

public void setCpf(String cpf) {
    this.cpf = cpf;
}

public List<Curso> getCursos() {
    return cursos;
}

public void setCursos(List<Curso> cursos) {
    this.cursos = cursos;
}


    
}
