package br.com.restaurante.fornecedores.dao.impl;

import br.com.restaurante.fornecedores.connection.ConexaoBD;
import br.com.restaurante.fornecedores.dao.OfertaFornecedorDAO;
import br.com.restaurante.fornecedores.entidades.OfertaFornecedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OfertaFornecedorJdbcDAO implements OfertaFornecedorDAO {

    private final Connection conexao = ConexaoBD.getInstancia().getConexao();

    @Override
    public void salvar(OfertaFornecedor o) {
        String sql = "INSERT INTO OFERTAS_FORNECEDOR " +
                "(FORNECEDOR_ID, CODIGO_ITEM, PRECO, PRAZO_DIAS, QTD_MINIMA) " +
                "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, o.getFornecedorId());
            stmt.setString(2, o.getCodigoItem());
            stmt.setDouble(3, o.getPreco());
            stmt.setInt(4, o.getPrazoDias());
            stmt.setInt(5, o.getQtdMinima());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void atualizar(OfertaFornecedor o) {
        String sql = "UPDATE OFERTAS_FORNECEDOR SET PRECO=?, PRAZO_DIAS=?, QTD_MINIMA=? " +
                "WHERE FORNECEDOR_ID=? AND CODIGO_ITEM=?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setDouble(1, o.getPreco());
            stmt.setInt(2, o.getPrazoDias());
            stmt.setInt(3, o.getQtdMinima());
            stmt.setInt(4, o.getFornecedorId());
            stmt.setString(5, o.getCodigoItem());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deletar(int fornecedorId, String codigoItem) {
        String sql = "DELETE FROM OFERTAS_FORNECEDOR WHERE FORNECEDOR_ID=? AND CODIGO_ITEM=?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, fornecedorId);
            stmt.setString(2, codigoItem);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<OfertaFornecedor> listarRankingPorItem(String codigoItem) {
        String sql = "SELECT FORNECEDOR_ID, CODIGO_ITEM, PRECO, PRAZO_DIAS, QTD_MINIMA " +
                "FROM OFERTAS_FORNECEDOR WHERE CODIGO_ITEM=? " +
                "ORDER BY PRECO ASC, PRAZO_DIAS ASC";
        List<OfertaFornecedor> lista = new ArrayList<>();
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, codigoItem);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) lista.add(map(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    private OfertaFornecedor map(ResultSet rs) throws SQLException {
        OfertaFornecedor o = new OfertaFornecedor();
        o.setFornecedorId(rs.getInt("FORNECEDOR_ID"));
        o.setCodigoItem(rs.getString("CODIGO_ITEM"));
        o.setPreco(rs.getDouble("PRECO"));
        o.setPrazoDias(rs.getInt("PRAZO_DIAS"));
        o.setQtdMinima(rs.getInt("QTD_MINIMA"));
        return o;
    }
}