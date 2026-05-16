package serratec.aula07.classes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "topicos")
public class Topico {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@NotBlank
@Size(max = 100)
@Column(nullable = false, length = 100)
private String titulo;

private Integer cargaHoraria;

@ManyToOne(fetch = FetchType.EAGER)
@JoinColumn(name = "id_curso")
private Curso curso;

public Topico() {
}

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getTitulo() {
    return titulo;
}

public void setTitulo(String titulo) {
    this.titulo = titulo;
}

public Integer getCargaHoraria() {
    return cargaHoraria;
}

public void setCargaHoraria(Integer cargaHoraria) {
    this.cargaHoraria = cargaHoraria;
}

public Curso getCurso() {
    return curso;
}

public void setCurso(Curso curso) {
    this.curso = curso;
}


   
}
