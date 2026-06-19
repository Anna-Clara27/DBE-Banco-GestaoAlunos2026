package br.com.anna.gestaoalunos2026.handle;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import br.com.anna.gestaoalunos2026.exceptions.AcessoNaoAutorizadoException;
import br.com.anna.gestaoalunos2026.exceptions.ExceptionResponse;
import br.com.anna.gestaoalunos2026.exceptions.RequisicaoInvalidaException;
import br.com.anna.gestaoalunos2026.exceptions.ResourceNotFoundException;

@ControllerAdvice
@RestController
public class CustomExceptionHandler extends ResponseEntityExceptionHandler{

 @ExceptionHandler(Exception.class)
    public final ResponseEntity<ExceptionResponse>handleAllExceptions(Exception ex, WebRequest request){
        return new ResponseEntity<>(new ExceptionResponse(new Date(), ex.getMessage(), request.getDescription(false)), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(RequisicaoInvalidaException.class)
    public final ResponseEntity<ExceptionResponse>handleBadRequestExceptions(Exception ex, WebRequest request){
        return new ResponseEntity<>(new ExceptionResponse(new Date(), ex.getMessage(), request.getDescription(false)), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AcessoNaoAutorizadoException.class)
    public final ResponseEntity<ExceptionResponse> handleUnauthorizedExceptions(Exception ex, WebRequest request){
        return new ResponseEntity<>(new ExceptionResponse(new Date(), ex.getMessage(), request.getDescription(false)), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public final ResponseEntity<ExceptionResponse>handleNotFoundExceptions(Exception ex, WebRequest request){
        return new ResponseEntity<>(new ExceptionResponse(new Date(), ex.getMessage(), request.getDescription(false)), HttpStatus.NOT_FOUND);
    }

}