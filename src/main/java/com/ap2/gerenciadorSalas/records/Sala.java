package com.ap2.gerenciadorSalas.records;

import com.ap2.gerenciadorSalas.enums.TipoSala;

public record Sala (int id, String numero, String andar, TipoSala tipo){
}
