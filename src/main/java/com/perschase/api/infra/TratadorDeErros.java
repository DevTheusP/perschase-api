package com.perschase.api.infra;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice // Diz pro Spring: "Eu capturo erros de todos os controllers"
public class TratadorDeErros {

    @ExceptionHandler(MethodArgumentNotValidException.class) // Captura erro 400 de validação
    public ResponseEntity tratarErro400(MethodArgumentNotValidException ex) {
        // Pega os erros dos campos
        var erros = ex.getFieldErrors();

        // Converte para uma lista do nosso DTO (DadosErroValidacao)
        return ResponseEntity.badRequest().body(erros.stream()
                .map(DadosErroValidacao::new)
                .toList());
    }

    // Record: Um jeito rápido do Java criar classes que só tem dados (sem getters/setters chatos)
    private record DadosErroValidacao(String campo, String mensagem) {
        public DadosErroValidacao(FieldError erro) {
            this(erro.getField(), erro.getDefaultMessage());
        }
    }
}