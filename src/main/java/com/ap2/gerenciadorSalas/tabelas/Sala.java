package com.ap2.gerenciadorSalas.tabelas;

import com.ap2.gerenciadorSalas.enums.Andar;
import com.ap2.gerenciadorSalas.enums.TipoSala;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Sala {
    private int id;
    private Andar andar;
    private String numero;
    private TipoSala tipo;
}
