package serratec.aula05.classes;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Embeddable
public class Caracteristica {

    private String renavam;
    private String chassi;
    private Long ano;
    private String cor;

    @Enumerated(EnumType.STRING)
    private Categoria categoria;
    
    @Enumerated(EnumType.ORDINAL)
    private Combustivel combustivel;



}
