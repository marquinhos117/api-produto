package com.gestaoprodutos.handle;

import com.gestaoprodutos.exceptions.ExceptionResponse;
import com.gestaoprodutos.exceptions.ProdutoNaoEncontradoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Date;

//handler global que captura os erros da aplicacao
@ControllerAdvice
@RestController
public class CustomExceptionHandler extends ResponseEntityExceptionHandler {

    //trata produto nao encontrado - retorna 404
    @ExceptionHandler(ProdutoNaoEncontradoException.class)
    public ResponseEntity<ExceptionResponse> handleProdutoNaoEncontrado(ProdutoNaoEncontradoException ex, WebRequest request) {
        ExceptionResponse resposta = new ExceptionResponse(
                new Date(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(resposta, HttpStatus.NOT_FOUND);
    }

    //trata qualquer outro erro nao previsto - retorna 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleGenericException(Exception ex, WebRequest request) {
        ExceptionResponse resposta = new ExceptionResponse(
                new Date(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(resposta, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
