package mx.edu.utez.gmuback.utils;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class APIResponse {
    private String message;
    private Object data;
    private boolean error;
    private HttpStatus status;

    //Mandar mensaje
    public APIResponse(String message, HttpStatus status) {
        this.message = message;
        this.status = status;
    }

    //Mandar mensaje y data (cuerpo)
    public APIResponse(String message, Object data, HttpStatus status) {
        this.message = message;
        this.data = data;
        this.status = status;
    }

    //Mandar un mensaje de error
    public APIResponse(String message, boolean error, HttpStatus status) {
        this.message = message;
        this.error = error;
        this.status = status;
    }
}
