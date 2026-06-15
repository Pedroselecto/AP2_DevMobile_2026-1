package com.ap2.gerenciadorSalas.mapper;

import com.ap2.gerenciadorSalas.dto.AulaResponseDto;
import com.ap2.gerenciadorSalas.repositories.SalaRepository;
import com.ap2.gerenciadorSalas.tabelas.Aula;
import com.ap2.gerenciadorSalas.tabelas.Sala;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AulaMapper {

    // O Mapper agora tem acesso ao repositório para buscar as salas
    private final SalaRepository salaRepository;

    public AulaMapper(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    public AulaResponseDto converterParaDto(Aula aula, Sala sala) {
        String localizacao = (sala != null)
                ? sala.getAndar() + " - Sala " + sala.getNumero()
                : "Sala não definida";

        return new AulaResponseDto(
                aula.getId(),
                aula.getNome(),
                aula.getTurno(),
                aula.getCurso(),
                aula.getDia_da_semana(),
                aula.getHorario_inicio(),
                aula.getHorario_fim(),
                aula.getProfessor(),
                localizacao
        );
    }

    public List<AulaResponseDto> converterListaParaDto(List<Aula> aulas) {
        return aulas.stream()
                .map(aula -> {
                    Sala sala = salaRepository.buscarPorId(aula.getSala_id());
                    return converterParaDto(aula, sala);
                })
                .toList();
    }
}