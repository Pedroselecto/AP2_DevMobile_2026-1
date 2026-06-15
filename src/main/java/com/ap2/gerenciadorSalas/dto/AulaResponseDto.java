package com.ap2.gerenciadorSalas.dto;

import com.ap2.gerenciadorSalas.enums.Curso;
import com.ap2.gerenciadorSalas.enums.DiaDaSemana;
import com.ap2.gerenciadorSalas.enums.Turno;

import java.time.LocalTime;

public record AulaResponseDto(

        int id,
        String disciplina,
        Turno turno,
        Curso curso,
        DiaDaSemana diaDaSemana,
        LocalTime horarioInicio,
        LocalTime horarioFim,
        String professor,

        String localizacaoDaSala
) {

}
