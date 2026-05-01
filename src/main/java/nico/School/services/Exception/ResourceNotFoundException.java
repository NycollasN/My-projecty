//essa class é responsavel por mandar a mensagem de erro caso o id de algum aluno não exita


package nico.School.services.Exception;

import java.io.Serial;

public class ResourceNotFoundException extends RuntimeException{
    @Serial
    private static final long serialVersionUID = -6079237638342248019L;

    public ResourceNotFoundException(Object id){
        super("Resouce not found, id:" + id);
    }
}
