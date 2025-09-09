package br.com.restaurante.fornecedores.dao;

import br.com.restaurante.fornecedores.entidades.Fornecedor;

import java.util.List;

public interface FornecedorDAO {
    void salvar(Fornecedor fornecedor);
    void atualizar(Fornecedor fornecedor);
    void deletar(int id);
    List<Fornecedor> listarTodos();

    Fornecedor buscarPorCnpj(String cnpj);
}
