package Serratec.aula03.classes;

import jakarta.persistence.Entity;

@Entity
public class ClienteVip extends Cliente {

    private String consultorResponsavel;

    public String getConsultorResponsavel() {
        return consultorResponsavel;
    }

    public void setConsultorResponsavel(String consultorResponsavel) {
        this.consultorResponsavel = consultorResponsavel;
    }
}
