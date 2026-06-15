package com.ap2.gerenciadorSalas.mapper;

import com.ap2.gerenciadorSalas.dto.SalaResponseDto;
import com.ap2.gerenciadorSalas.tabelas.Sala;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SalaMapper {

    public SalaResponseDto converterParaDto(Sala sala) {
        return new SalaResponseDto(
                sala.getId(),
                sala.getAndar(),
                sala.getNumero(),
                sala.getTipo()
        );
    }

    public List<SalaResponseDto> converterListaParaDto(List<Sala> salas) {
        return salas.stream()
                .map(this::converterParaDto)
                .collect(Collectors.toList());
    }
}