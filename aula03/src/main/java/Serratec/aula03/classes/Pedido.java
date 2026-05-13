package Serratec.aula03.classes;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;



@Entity
@Table(name = "pedido")
public class Pedido {

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
@Column(name = "id_pedido")
private Long id;

@Size(max = 60, message = "Maximo de caracteres 60 ")
@Column(name ="descricao", nullable = false, length = 60)
private String descricao;

@Min(value = 1, message = "O valor deve ser igual ou maior que o definido ")
@Column(name = "total", nullable = false)
private BigDecimal total;

@PastOrPresent(message = "A data deve estar no passado ou deve ser o dia de hoje ")
@Column(name = "data_pedido", nullable = false)
private LocalDate dataPedido;

public Pedido() {
}

public Pedido(Long id, String descricao, BigDecimal total, LocalDate dataPedido) {
    this.id = id;
    this.descricao = descricao;
    this.total = total;
    this.dataPedido = dataPedido;
}

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getDescricao() {
    return descricao;
}

public void setDescricao(String descricao) {
    this.descricao = descricao;
}

public BigDecimal getTotal() {
    return total;
}

public void setTotal(BigDecimal total) {
    this.total = total;
}

public LocalDate getDataPedido() {
    return dataPedido;
}

public void setDataPedido(LocalDate dataPedido) {
    this.dataPedido = dataPedido;
}














}





