package br.com.restaurante.fornecedores.app;

import br.com.restaurante.fornecedores.connection.ConexaoBD;

import java.sql.*;

public class TestaConexao {
    public static void main(String[] args) throws Exception {
        try (Connection c = ConexaoBD.getInstancia().getConexao();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT 1 FROM dual")) {
            if (rs.next()) System.out.println("Oracle ok! Resultado: " + rs.getInt(1));
        }
    }
}
