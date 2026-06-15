package com.ap2.gerenciadorSalas.repositories;

import com.ap2.gerenciadorSalas.Conector;

import java.lang.reflect.Field;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class RepositoryBase {
    protected void executarUpdate(String sql, Object... parametros) {
        try (Connection conexao = Conector.getInstance().criaConexao();
             PreparedStatement preparedStatement = conexao.prepareStatement(sql)) {

            for (int i = 0; i < parametros.length; i++) {
                preparedStatement.setObject(i + 1, parametros[i]);
            }
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao executar comando: " + e);
        }
    }

    protected <T> List<T> listarElementos(Class<T> classe, String tabela, String... colunas) {

        String campos = String.join(", ", colunas);
        String sql = "SELECT " + campos + " FROM " + tabela;

        List<T> listaDeElementos = new ArrayList<>();

        try (Connection conexao = Conector.getInstance().criaConexao();
             PreparedStatement preparedStatement = conexao.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                T objeto = classe.getDeclaredConstructor().newInstance();

                for (String coluna : colunas) {
                    Field atributo = classe.getDeclaredField(coluna);
                    atributo.setAccessible(true);

                    Object valor = resultSet.getObject(coluna);

                    if (valor != null) {
                        if (atributo.getType().isEnum()) {
                            Class<? extends Enum> tipoEnum = (Class<? extends Enum>) atributo.getType();
                            valor = Enum.valueOf(tipoEnum, valor.toString());
                        }
                        else if (atributo.getType() == LocalDate.class && valor instanceof Date) {
                            valor = ((Date) valor).toLocalDate();
                        }
                        else if (atributo.getType() == LocalTime.class && valor instanceof Time) {
                            valor = ((Time) valor).toLocalTime();
                        }
                    }

                    atributo.set(objeto, valor);
                }

                listaDeElementos.add(objeto);
            }

        } catch (Exception e) {
            System.out.println("Erro na listagem da tabela:" + e);
        }

        return listaDeElementos;
    }

    protected <T> List<T> listarElementosComFiltro(Class<T> classe, String tabela, String condicao, Object parametroFiltro, String... colunas) {

        String campos = String.join(", ", colunas);

        String sql = "SELECT " + campos + " FROM " + tabela + " WHERE " + condicao;

        List<T> listaDeElementos = new ArrayList<>();

        try (java.sql.Connection conexao = Conector.getInstance().criaConexao();
             java.sql.PreparedStatement preparedStatement = conexao.prepareStatement(sql)) {

            // Injeta o parâmetro de filtro na interrogação do WHERE
            preparedStatement.setObject(1, parametroFiltro);

            try (java.sql.ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    T objeto = classe.getDeclaredConstructor().newInstance();

                    for (String coluna : colunas) {
                        java.lang.reflect.Field atributo = classe.getDeclaredField(coluna);
                        atributo.setAccessible(true);

                        Object valorBanco = resultSet.getObject(coluna);

                        if (valorBanco != null) {
                            if (atributo.getType().isEnum()) {
                                Class<? extends Enum> tipoEnum = (Class<? extends Enum>) atributo.getType();
                                valorBanco = Enum.valueOf(tipoEnum, valorBanco.toString());
                            }
                            else if (atributo.getType() == java.time.LocalDate.class && valorBanco instanceof java.sql.Date) {
                                valorBanco = ((java.sql.Date) valorBanco).toLocalDate();
                            }
                            else if (atributo.getType() == java.time.LocalTime.class && valorBanco instanceof java.sql.Time) {
                                valorBanco = ((java.sql.Time) valorBanco).toLocalTime();
                            }
                        }

                        atributo.set(objeto, valorBanco);
                    }
                    listaDeElementos.add(objeto);
                }
            }

        } catch (Exception e) {
            System.out.println("Erro na listagem com filtro: " + e);
        }

        return listaDeElementos;
    }


    protected <T> List<T> listarElementosComFiltrosDinamicos(Class<T> classe, String tabela, String clausulaWhere, List<Object> parametros, String... colunas) {

        String campos = String.join(", ", colunas);
        String sql = "SELECT " + campos + " FROM " + tabela;

        // Só adiciona o WHERE se houver alguma condição
        if (clausulaWhere != null && !clausulaWhere.trim().isEmpty()) {
            sql += " WHERE " + clausulaWhere;
        }

        List<T> listaDeElementos = new ArrayList<>();

        try (java.sql.Connection conexao = Conector.getInstance().criaConexao();
             java.sql.PreparedStatement preparedStatement = conexao.prepareStatement(sql)) {

            // Injeta os parâmetros na ordem correta
            for (int i = 0; i < parametros.size(); i++) {
                preparedStatement.setObject(i + 1, parametros.get(i));
            }

            try (java.sql.ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    T objeto = classe.getDeclaredConstructor().newInstance();

                    for (String coluna : colunas) {
                        java.lang.reflect.Field atributo = classe.getDeclaredField(coluna);
                        atributo.setAccessible(true);

                        Object valorBanco = resultSet.getObject(coluna);

                        if (valorBanco != null) {
                            if (atributo.getType().isEnum()) {
                                Class<? extends Enum> tipoEnum = (Class<? extends Enum>) atributo.getType();
                                valorBanco = Enum.valueOf(tipoEnum, valorBanco.toString());
                            }
                            else if (atributo.getType() == java.time.LocalDate.class && valorBanco instanceof java.sql.Date) {
                                valorBanco = ((java.sql.Date) valorBanco).toLocalDate();
                            }
                            else if (atributo.getType() == java.time.LocalTime.class && valorBanco instanceof java.sql.Time) {
                                valorBanco = ((java.sql.Time) valorBanco).toLocalTime();
                            }
                        }
                        atributo.set(objeto, valorBanco);
                    }
                    listaDeElementos.add(objeto);
                }
            }
        } catch (Exception e) {
            System.out.println("Erro na listagem dinâmica: " + e);
        }

        return listaDeElementos;
    }
}
