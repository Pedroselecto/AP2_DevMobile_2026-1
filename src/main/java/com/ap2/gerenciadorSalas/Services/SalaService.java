package com.ap2.gerenciadorSalas.Services;

import com.ap2.gerenciadorSalas.enums.Andar;
import com.ap2.gerenciadorSalas.enums.TipoSala;
import com.ap2.gerenciadorSalas.repositories.SalaRepository;
import org.springframework.stereotype.Service;

@Service
public class SalaService {

    private final SalaRepository salaRepository;

    public SalaService(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    public void cadastrarNovaSala(Andar andar, String numero, TipoSala tipo) {
        if (salaRepository.existeSala(andar, numero)) {
            throw new IllegalStateException("Cadastro bloqueado: Já existe uma sala '" + numero + "' cadastrada no " + andar + ".");
        }

        salaRepository.adicionarSala(andar, numero, tipo);
    }
}
