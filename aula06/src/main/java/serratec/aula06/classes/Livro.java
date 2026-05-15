package serratec.aula06.classes;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class Livro {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@NotBlank
@Size(max = 100)
private String titulo;

private String isbn;

private Integer anoPublicacao;

@DecimalMin("9.90")
private BigDecimal preco;

@ManyToOne
@JoinColumn(name = "id_editora")
private Editora editora;

 @OneToMany(mappedBy = "livro")
private List<Avaliacao> avaliacoes = new ArrayList<>();

public Livro() {
}

public Livro(Long id, @NotBlank @Size(max = 100) String titulo, String isbn, Integer anoPublicacao,
        @DecimalMin("9.90") BigDecimal preco, Editora editora) {
    this.id = id;
    this.titulo = titulo;
    this.isbn = isbn;
    this.anoPublicacao = anoPublicacao;
    this.preco = preco;
    this.editora = editora;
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

public String getIsbn() {
    return isbn;
}

public void setIsbn(String isbn) {
    this.isbn = isbn;
}

public Integer getAnoPublicacao() {
    return anoPublicacao;
}

public void setAnoPublicacao(Integer anoPublicacao) {
    this.anoPublicacao = anoPublicacao;
}

public BigDecimal getPreco() {
    return preco;
}

public void setPreco(BigDecimal preco) {
    this.preco = preco;
}

public Editora getEditora() {
    return editora;
}

public void setEditora(Editora editora) {
    this.editora = editora;
}






}
