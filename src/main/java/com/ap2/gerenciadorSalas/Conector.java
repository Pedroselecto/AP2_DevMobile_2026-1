package com.ap2.gerenciadorSalas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conector {

    private static Conector instancia;

    String jdbcUrl = "jdbc:mysql://localhost:3306/gerenciadorsalas";
    String user = "root";
    String password = "152324@Pe";

    private Conector(){}

    public static Conector getInstance(){
        if (instancia == null){
            instancia = new Conector();
        }
        return instancia;
    }

    public Connection criaConexao() throws SQLException {
        return DriverManager.getConnection(jdbcUrl, user, password);
    }
}
