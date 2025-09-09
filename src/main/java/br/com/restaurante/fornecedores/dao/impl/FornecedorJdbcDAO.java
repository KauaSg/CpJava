package br.com.restaurante.fornecedores.dao.impl;

import br.com.restaurante.fornecedores.connection.ConexaoBD;
import br.com.restaurante.fornecedores.dao.FornecedorDAO;
import br.com.restaurante.fornecedores.entidades.Fornecedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FornecedorJdbcDAO implements FornecedorDAO {

    private final Connection conexao = ConexaoBD.getInstancia().getConexao();

    @Override
    public void salvar(Fornecedor f) {
        final String insert = "INSERT INTO FORNECEDORES " +
                "(NOME, CNPJ, EMAIL, TELEFONE, CATEGORIA, NOTA, ATIVO) " +
                "VALUES (?, ?, ?, ?, ?, ?, 1)";
        try (PreparedStatement stmt = conexao.prepareStatement(insert)) {
            stmt.setString(1, f.getNome());
            stmt.setString(2, f.getCnpj());
            stmt.setString(3, f.getEmail());
            stmt.setString(4, f.getTelefone());
            stmt.setString(5, f.getCategoria());
            stmt.setDouble(6, f.getNota());
            stmt.executeUpdate();

            Fornecedor salvo = buscarPorCnpj(f.getCnpj());
            if (salvo != null) f.setId(salvo.getId());

        } catch (SQLException e) {
            if (e.getErrorCode() == 1) {
                Fornecedor existente = buscarPorCnpj(f.getCnpj());
                if (existente != null) { f.setId(existente.getId()); return; }
            }
            throw new RuntimeException("Erro ao salvar fornecedor", e);
        }
    }


    @Override
    public void atualizar(Fornecedor f) {
        String sql = "UPDATE FORNECEDORES SET " +
                "NOME=?, CNPJ=?, EMAIL=?, TELEFONE=?, CATEGORIA=?, NOTA=?, ATIVO=? " +
                "WHERE ID=?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, f.getNome());
            stmt.setString(2, f.getCnpj());
            stmt.setString(3, f.getEmail());
            stmt.setString(4, f.getTelefone());
            stmt.setString(5, f.getCategoria());
            stmt.setDouble(6, f.getNota());
            stmt.setInt(7, f.isAtivo() ? 1 : 0);
            stmt.setInt(8, f.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM FORNECEDORES WHERE ID=?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Fornecedor> listarTodos() {
        String sql = "SELECT ID, NOME, CNPJ, EMAIL, TELEFONE, CATEGORIA, NOTA, ATIVO " +
                "FROM FORNECEDORES ORDER BY NOME";
        List<Fornecedor> lista = new ArrayList<>();
        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public Fornecedor buscarPorCnpj(String cnpj) {
        String sql = "SELECT ID, NOME, CNPJ, EMAIL, TELEFONE, CATEGORIA, NOTA, ATIVO FROM FORNECEDORES WHERE CNPJ=?";
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, cnpj);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private Fornecedor map(ResultSet rs) throws SQLException {
        Fornecedor f = new Fornecedor();
        f.setId(rs.getInt("ID"));
        f.setNome(rs.getString("NOME"));
        f.setCnpj(rs.getString("CNPJ"));
        f.setEmail(rs.getString("EMAIL"));
        f.setTelefone(rs.getString("TELEFONE"));
        f.setCategoria(rs.getString("CATEGORIA"));
        f.setNota(rs.getDouble("NOTA"));
        f.setAtivo(rs.getInt("ATIVO") == 1);
        return f;
    }
}