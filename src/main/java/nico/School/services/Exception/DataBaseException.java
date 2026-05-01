package nico.School.services.Exception;

import java.io.Serial;

public class DataBaseException extends RuntimeException{
    @Serial
    private static final long serialVersionUID = 2841358583171655736L;
    //se der algum erro dentro do banco de dados  vai retornar o erro
    public DataBaseException(String masg){
        super(masg);
    }
}
