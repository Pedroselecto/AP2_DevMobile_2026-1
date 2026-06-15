package com.ap2.gerenciadorSalas.tabelas;

import com.ap2.gerenciadorSalas.enums.Curso;
import com.ap2.gerenciadorSalas.enums.DiaDaSemana;
import com.ap2.gerenciadorSalas.enums.Turno;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalTime;

@Data
@NoArgsConstructor
public class Aula {
    private int id;
    private String nome;
    private Turno turno;
    private Curso curso;
    private DiaDaSemana dia_da_semana;
    private LocalTime horario_inicio;
    private LocalTime horario_fim;
    private String professor;
    private int sala_id;
}
