package com.ap2.gerenciadorSalas.dto;

import com.ap2.gerenciadorSalas.enums.Andar;
import com.ap2.gerenciadorSalas.enums.TipoSala;

public record SalaResponseDto(
        int id,
        Andar andar,
        String numero,
        TipoSala tipo
) {
}