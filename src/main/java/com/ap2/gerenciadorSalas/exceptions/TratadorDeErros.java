package com.ap2.gerenciadorSalas.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class TratadorDeErros {

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<RespostaErro> tratarErroDeRegraDeNegocio(IllegalStateException excecao) {

        // Monta o nosso objeto de resposta com a mensagem que veio do Service e o código 400
        RespostaErro erro = new RespostaErro(excecao.getMessage(), HttpStatus.BAD_REQUEST.value());

        // Devolve o JSON formatado com o Status HTTP correto (400 - Bad Request)
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    // Captura o erro de horário de início maior que o horário de fim
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<RespostaErro> tratarArgumentoInvalido(IllegalArgumentException ex) {

        RespostaErro erro = new RespostaErro(ex.getMessage(), HttpStatus.BAD_REQUEST.value());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }
}
