package com.ap2.gerenciadorSalas.repositories;


import com.ap2.gerenciadorSalas.Conector;
import com.ap2.gerenciadorSalas.enums.Andar;
import com.ap2.gerenciadorSalas.enums.TipoSala;
import com.ap2.gerenciadorSalas.tabelas.Sala;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.List;

@Repository
public class SalaRepository extends RepositoryBase {

    public void adicionarSala(Andar andar, String numero, TipoSala tipo) {
        String sql = "INSERT INTO salas (andar, numero, tipo) VALUES (?, ?, ?)";
        executarUpdate(sql, andar.name(), numero, tipo.name());
    }

    public List<Sala> listarSalas() {
        return listarElementos(Sala.class, "salas", "id", "andar", "numero", "tipo");
    }

    public void deletarSala(int id) {
        String sql = "DELETE FROM salas WHERE id = ?";
        executarUpdate(sql, id);
    }

    public void atualizarSala(int id, Andar andar, String numero, TipoSala tipo) {
        String sql = "UPDATE salas SET andar = ?, numero = ?, tipo = ? WHERE id = ?";
        executarUpdate(sql, andar.name(), numero, tipo.name(), id);
    }

    public boolean existeSala(Andar andar, String numero) {
        String sql = "SELECT COUNT(*) FROM salas WHERE andar = ? AND numero = ?";

        try (java.sql.Connection conexao = Conector.getInstance().criaConexao();
             java.sql.PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, andar.name());
            stmt.setString(2, numero);

            try (java.sql.ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0; // Se a contagem for maior que 0, a sala já existe
                }
            }

        } catch (Exception e) {
            System.out.println("Erro ao verificar existência da sala: " + e);
        }
        return false;
    }

    public Sala buscarPorId(int id) {
        List<Sala> resultado = listarElementosComFiltro(
                Sala.class,
                "salas",
                "id = ?", id,
                "id", "andar", "numero", "tipo"
        );

        // Se a lista não estiver vazia, retorna a sala. Se estiver, retorna null.
        return resultado.isEmpty() ? null : resultado.get(0);
    }

}