package serratec.aula06.request;

import java.math.BigDecimal;

public class LivroRequest {

    private String titulo;
    private String isbn;
    private Integer anoPublicacao;
    private BigDecimal preco;
    private Long idEditora;
    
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
    public Long getIdEditora() {
        return idEditora;
    }
    public void setIdEditora(Long idEditora) {
        this.idEditora = idEditora;
    }




}