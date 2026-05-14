package Serratec.aula03.Enuns;

import com.fasterxml.jackson.annotation.JsonCreator;

import Serratec.aula03.exception.EnumValidationException;



public enum TipoCliente {

    PF,
    PJ;



    @JsonCreator
    public static TipoCliente tipoCliente(String value)throws EnumValidationException{
        for(TipoCliente tipo : values()){
            if(value.equals(tipo.name())){
                return tipo;
            }
            
        }
            throw new EnumValidationException("Categoria Invalida. Valores validos: PF, PJ. ");
        }
}