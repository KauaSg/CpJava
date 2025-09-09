package br.com.restaurante.fornecedores.dao;

import br.com.restaurante.fornecedores.entidades.OfertaFornecedor;
import java.util.List;

public interface OfertaFornecedorDAO {
    void salvar(OfertaFornecedor oferta);
    void atualizar(OfertaFornecedor oferta);
    void deletar(int fornecedorId, String codigoItem);
    List<OfertaFornecedor> listarRankingPorItem(String codigoItem);
}