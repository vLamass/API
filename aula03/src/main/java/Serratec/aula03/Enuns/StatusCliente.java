package Serratec.aula03.Enuns;

import Serratec.aula03.exception.EnumValidationException;

public enum StatusCliente {

    Ativo,
    Inativo,
    Bloqueado;

    public static StatusCliente statusCliente(String value)throws EnumValidationException{
        for(StatusCliente s : values()){
            if(value.equals(s.name())){
                return s;
            }
        }
        throw new  EnumValidationException("O Status de Cliente não existe. ");
    }
}
