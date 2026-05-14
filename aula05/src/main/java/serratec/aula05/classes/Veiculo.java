package serratec.aula05.classes;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import serratec.aula05.Enumerate.Combustivel;

@Entity
@Table(name= "veiculo")
public class Veiculo {

    
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)    
private Long id;

@NotBlank(message = "placa e obrigatoria")
@Size(max = 7)
@Column(nullable = false, length = 30)
private String placa;

@NotBlank(message = "marca e obrigatoria")
@Size(max = 7)
@Column(nullable = false, length = 30)
private String marca;

@Embedded
private Caracteristica caracteristica;
@Embedded
private Combustivel combustivel;

public Veiculo() {
}

public Veiculo(Long id, @NotBlank(message = "placa e obrigatoria") @Size(max = 7) String placa,
        @NotBlank(message = "marca e obrigatoria") @Size(max = 7) String marca, Caracteristica caracteristica,
        Combustivel combustivel) {
    this.id = id;
    this.placa = placa;
    this.marca = marca;
    this.caracteristica = caracteristica;
    this.combustivel = combustivel;
}

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getPlaca() {
    return placa;
}

public void setPlaca(String placa) {
    this.placa = placa;
}

public String getMarca() {
    return marca;
}

public void setMarca(String marca) {
    this.marca = marca;
}

public Caracteristica getCaracteristica() {
    return caracteristica;
}

public void setCaracteristica(Caracteristica caracteristica) {
    this.caracteristica = caracteristica;
}

public Combustivel getCombustivel() {
    return combustivel;
}

public void setCombustivel(Combustivel combustivel) {
    this.combustivel = combustivel;
}



}
