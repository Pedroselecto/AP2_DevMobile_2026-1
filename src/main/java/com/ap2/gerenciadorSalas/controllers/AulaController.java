package com.ap2.gerenciadorSalas.controllers;

import com.ap2.gerenciadorSalas.Services.AulaService;
import com.ap2.gerenciadorSalas.dto.AulaResponseDto;
import com.ap2.gerenciadorSalas.enums.Curso;
import com.ap2.gerenciadorSalas.enums.DiaDaSemana;
import com.ap2.gerenciadorSalas.enums.TipoSala;
import com.ap2.gerenciadorSalas.enums.Turno;
import com.ap2.gerenciadorSalas.mapper.AulaMapper;
import com.ap2.gerenciadorSalas.repositories.AulaRepository;
import com.ap2.gerenciadorSalas.repositories.SalaRepository;
import com.ap2.gerenciadorSalas.tabelas.Aula;
import com.ap2.gerenciadorSalas.tabelas.Sala;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;


@RestController
@RequestMapping("/aulas")
public class AulaController {

    private final AulaRepository aulaRepository;
    private final AulaService aulaService;
    private final AulaMapper aulaMapper;


    public AulaController(AulaRepository aulaRepository, AulaService aulaService, AulaMapper aulaMapper) {
        this.aulaRepository = aulaRepository;
        this.aulaService = aulaService;
        this.aulaMapper = aulaMapper;
    }

    @PostMapping
    @Operation(summary = "Cadastra nova aula")
    public void cadastrarAula(
            @RequestParam String nome,
            @RequestParam Turno turno,
            @RequestParam Curso curso,
            @RequestParam LocalTime horario_inicio,
            @RequestParam LocalTime horario_fim,
            @RequestParam String professor,
            @RequestParam DiaDaSemana dia,
            @RequestParam int sala_id) {
        aulaService.agendarNovaAula(
                nome,
                turno,
                curso,
                dia,
                horario_inicio,
                horario_fim,
                professor,
                sala_id
        );
    }

    @DeleteMapping("/{id}")
    public void deletarAula(@PathVariable int id) {
        aulaRepository.deletarAula(id);
    }

    @GetMapping
    @Operation(summary = "Lista todas as aulas")
    public List<AulaResponseDto> listarAulas() {
        List<Aula> aulasNoBanco = aulaRepository.listarAulas();
        return aulaMapper.converterListaParaDto(aulasNoBanco);
    }

    @PutMapping("/{id}")
    public void atualizarAula(
            @PathVariable int id,
            @RequestParam String nome,
            @RequestParam Turno turno,
            @RequestParam Curso curso,
            @RequestParam DiaDaSemana dia_da_semana,
            @RequestParam LocalTime horario_inicio,
            @RequestParam LocalTime horario_fim,
            @RequestParam String professor,
            @RequestParam int sala_id) {

        aulaRepository.atualizarAula(
                id,
                nome,
                turno,
                curso,
                dia_da_semana,
                horario_inicio,
                horario_fim,
                professor,
                sala_id
        );
    }

    @GetMapping("/filtrar")
    public List<AulaResponseDto> buscarAulasPorDia(@RequestParam DiaDaSemana dia) {
        List<Aula> aulasNoBanco = aulaRepository.buscarPorDia(dia);
        return aulaMapper.converterListaParaDto(aulasNoBanco);
    }

    @GetMapping("/aulasfiltradas")
    public List<AulaResponseDto> filtrarAulas(
            @RequestParam(required = false) Turno turno,
            @RequestParam(required = false) Curso curso,
            @RequestParam(required = false) String professor) {

        List<Aula> aulasNoBanco = aulaRepository.buscarAulasComFiltros(turno, curso, professor);
        return aulaMapper.converterListaParaDto(aulasNoBanco);
    }
}
