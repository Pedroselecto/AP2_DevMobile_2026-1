package com.ap2.gerenciadorSalas.Services;

import com.ap2.gerenciadorSalas.enums.Curso;
import com.ap2.gerenciadorSalas.enums.DiaDaSemana;
import com.ap2.gerenciadorSalas.enums.Turno;
import com.ap2.gerenciadorSalas.repositories.AulaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalTime;

@Service
public class AulaService {

    private final AulaRepository aulaRepository;

    public AulaService(AulaRepository aulaRepository) {
        this.aulaRepository = aulaRepository;
    }

    public void agendarNovaAula(String nome, Turno turno, Curso curso, DiaDaSemana diaDaSemana,
                                LocalTime horarioInicio, LocalTime horarioFim, String professor, int salaId) {

        // 1ª Regra: O horário de início não pode ser depois ou igual ao horário de fim
        if (horarioInicio.isAfter(horarioFim) || horarioInicio.equals(horarioFim)) {
            throw new IllegalArgumentException("O horário de início não pode ser maior ou igual ao horário de término.");
        }

        // 2ª Regra: Validação de Choque de Horários (A Regra de Ouro)
        boolean existeConflito = aulaRepository.existeChoqueDeHorario(salaId, diaDaSemana, horarioInicio, horarioFim);

        if (existeConflito) {
            // Interrompe o processo e devolve um erro antes de encostar no INSERT
            throw new IllegalStateException("Conflito de agendamento: Já existe uma aula cadastrada neste horário.");
        }

        // Se passou pelos dois "seguranças" acima, a aula é válida. Salvamos no banco!
        aulaRepository.adicionarAula(nome, turno, curso, diaDaSemana, horarioInicio, horarioFim, professor, salaId);
    }
}

