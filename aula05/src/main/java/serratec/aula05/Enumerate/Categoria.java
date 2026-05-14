package serratec.aula05.Enumerate;

import com.fasterxml.jackson.annotation.JsonCreator;

import serratec.aula05.exception.EnumValidationExecption;

public enum Categoria {

    HACTH,
    SEDAN,
    SUV,
    COMPACTO;

    

    @JsonCreator
    public static Categoria verifica(String value) throws EnumValidationExecption{
        for(Categoria c : values()){
            if(value.equals(c.name())){
                return c;
            }
        }
        throw new EnumValidationExecption("Categoria Invalida. Valores Validos: HACTH, SEDAN, SUV, COMPACTO. ");
    }
}
