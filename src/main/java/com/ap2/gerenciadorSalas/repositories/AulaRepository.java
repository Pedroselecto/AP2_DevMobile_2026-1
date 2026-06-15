package com.ap2.gerenciadorSalas.repositories;

import com.ap2.gerenciadorSalas.Conector;
import com.ap2.gerenciadorSalas.enums.Curso;
import com.ap2.gerenciadorSalas.enums.DiaDaSemana;
import com.ap2.gerenciadorSalas.enums.Turno;
import com.ap2.gerenciadorSalas.tabelas.Aula;
import org.springframework.stereotype.Repository;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AulaRepository extends RepositoryBase {

    public void adicionarAula(String nome, Turno turno, Curso curso, DiaDaSemana dia,
                              LocalTime hora_inicio, LocalTime hora_fim, String professor, int idSala) {
        String sql = "INSERT INTO aula (nome, turno, curso, dia_da_semana, horario_inicio, horario_fim, professor, sala_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        executarUpdate(sql, nome, turno.name(), curso.name(), dia.name(),  hora_inicio, hora_fim, professor, idSala);
    }

    public List<Aula> listarAulas() {

        return listarElementos(
                Aula.class, "aula", "id", "nome", "turno", "curso", "dia_da_semana", "horario_inicio", "horario_fim", "professor", "sala_id"
        );
    }

    public void deletarAula(int id) {
        String sql = "DELETE FROM aula WHERE id = ?";
        executarUpdate(sql, id);
    }

    public void atualizarAula(int id, String nome, Turno turno, Curso curso, DiaDaSemana dia_da_semana,
                              LocalTime horario_inicio, LocalTime horario_fim, String professor, int sala_id) {

        String sql = "UPDATE aula SET nome = ?, turno = ?, curso = ?, dia_da_semana = ?, horario_inicio = ?, horario_fim = ?, professor = ?, sala_id = ? WHERE id = ?";

        executarUpdate(sql, nome, turno.name(), curso.name(), dia_da_semana.name(), horario_inicio, horario_fim, professor, sala_id, id);
    }

    public boolean existeChoqueDeHorario(int salaId, DiaDaSemana dia, LocalTime inicio, LocalTime fim) {
        String sql = "SELECT COUNT(*) FROM aula WHERE sala_id = ? AND dia_da_semana = ? " +
                "AND horario_inicio < ? AND horario_fim > ?";

        try (java.sql.Connection conexao = Conector.getInstance().criaConexao();
             java.sql.PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, salaId);
            stmt.setString(2, dia.name());
            stmt.setObject(3, fim);    // O início no banco deve ser menor que o fim da nova aula
            stmt.setObject(4, inicio); // O fim no banco deve ser maior que o início da nova aula

            java.sql.ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0; // Se retornar mais que 0, existe conflito!
            }

        } catch (Exception e) {
            System.out.println("Erro ao verificar choque de horários: " + e);
        }
        return false;
    }

    public List<Aula> buscarPorDia(DiaDaSemana dia) {
        return listarElementosComFiltro(
                Aula.class,
                "aula",
                "dia_da_semana = ?", // A condição do WHERE
                dia.name(),          // O parâmetro que substitui a '?'
                "id", "nome", "turno", "curso", "dia_da_semana", "horario_inicio", "horario_fim", "professor", "sala_id"
        );
    }

    public List<Aula> buscarAulasComFiltros(Turno turno, Curso curso, String professor) {
        List<String> condicoes = new ArrayList<>();
        List<Object> parametros = new ArrayList<>();

        // 1. Verifica quais filtros foram passados e monta a lista de condições
        if (turno != null) {
            condicoes.add("turno = ?");
            parametros.add(turno.name());
        }

        if (curso != null) {
            condicoes.add("curso = ?");
            parametros.add(curso.name());
        }

        if (professor != null && !professor.trim().isEmpty()) {
            condicoes.add("professor LIKE ?");
            parametros.add("%" + professor + "%"); // O '%' diz ao MySQL para buscar a palavra em qualquer parte do nome
        }

        // 2. Une todas as condições com " AND ". Se estiver vazio, devolve ""
        String clausulaWhere = condicoes.isEmpty() ? "" : String.join(" AND ", condicoes);

        return listarElementosComFiltrosDinamicos(
                Aula.class,
                "aula",
                clausulaWhere,
                parametros,
                "id", "nome", "turno", "curso", "dia_da_semana", "horario_inicio", "horario_fim", "professor", "sala_id"
        );
    }
}
