package com.ap2.gerenciadorSalas.controllers;

import com.ap2.gerenciadorSalas.Services.SalaService;
import com.ap2.gerenciadorSalas.dto.SalaResponseDto;
import com.ap2.gerenciadorSalas.enums.Andar;
import com.ap2.gerenciadorSalas.enums.TipoSala;
import com.ap2.gerenciadorSalas.mapper.SalaMapper;
import com.ap2.gerenciadorSalas.repositories.SalaRepository;
import com.ap2.gerenciadorSalas.tabelas.Sala;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/salas")
public class SalaController {

    private final SalaService salaService;
    private final SalaRepository salaRepository;
    private final SalaMapper salaMapper; // Adicionamos o Mapper aqui

    public SalaController(SalaService salaService, SalaRepository salaRepository, SalaMapper salaMapper) {
        this.salaService = salaService;
        this.salaRepository = salaRepository;
        this.salaMapper = salaMapper;
    }

    @PostMapping
    @Operation(summary = "Cadastra nova sala")
    public void cadastrarSala(
            @RequestParam Andar andar,
            @RequestParam String numero,
            @RequestParam TipoSala tipo) {
        salaService.cadastrarNovaSala(andar, numero, tipo);
    }

    @GetMapping
    @Operation(summary = "Lista todas as salas cadastradas")
    public List<SalaResponseDto> listarTodas() {
        List<Sala> salasNoBanco = salaRepository.listarSalas();
        // Converte a tabela do banco para o JSON limpo do DTO
        return salaMapper.converterListaParaDto(salasNoBanco);
    }

    @DeleteMapping("/{id}")
    public void deletarSala(@PathVariable int id) {
        salaRepository.deletarSala(id);
    }

    @PutMapping("/{id}")
    public void atualizarSala(
            @PathVariable int id,
            @RequestParam Andar andar,
            @RequestParam String numero,
            @RequestParam TipoSala tipo) {

        salaRepository.atualizarSala(id, andar, numero, tipo);
    }
}