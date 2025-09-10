package br.com.restaurante.fornecedores.service;

import br.com.restaurante.fornecedores.dao.FornecedorDAO;
import br.com.restaurante.fornecedores.entidades.Fornecedor;
import br.com.restaurante.fornecedores.exception.FornecedorException;

import java.util.List;
import java.util.Objects;

/**
 * Serviço que encapsula regras de negócio para Fornecedor.
 * Usa o DAO para persistência.
 */
public class FornecedorService {

    private final FornecedorDAO dao;

    public FornecedorService(FornecedorDAO dao) {
        this.dao = Objects.requireNonNull(dao, "FornecedorDAO não pode ser nulo");
    }

    /**
     * Cadastra um novo fornecedor. Verifica se já existe fornecedor com mesmo CNPJ.
     */
    public void cadastrar(Fornecedor fornecedor) {
        if (fornecedor == null) {
            throw new FornecedorException("Fornecedor informado é nulo");
        }
        if (fornecedor.getCnpj() == null || fornecedor.getCnpj().trim().isEmpty()) {
            throw new FornecedorException("CNPJ é obrigatório para cadastro");
        }

        // valida duplicidade por CNPJ
        Fornecedor existente = dao.buscarPorCnpj(fornecedor.getCnpj());
        if (existente != null) {
            throw FornecedorException.jaExistePorCnpj(fornecedor.getCnpj());
        }

        dao.salvar(fornecedor);
    }

    /**
     * Atualiza um fornecedor já existente. Exige que exista registro com mesmo CNPJ (ou id).
     */
    public void atualizar(Fornecedor fornecedor) {
        if (fornecedor == null || fornecedor.getId() == null) {
            throw new FornecedorException("Fornecedor ou ID inválido para atualização");
        }
        dao.atualizar(fornecedor);
    }

    /**
     * Busca fornecedor por CNPJ. Se não existir, lança FornecedorException.
     */
    public Fornecedor buscarPorCnpjOuErro(String cnpj) {
        if (cnpj == null || cnpj.trim().isEmpty()) {
            throw new FornecedorException("CNPJ inválido para busca");
        }
        Fornecedor f = dao.buscarPorCnpj(cnpj);
        if (f == null) {
            throw FornecedorException.naoEncontradoPorCnpj(cnpj);
        }
        return f;
    }

    /**
     * Lista todos os fornecedores.
     */
    public List<Fornecedor> listarTodos() {
        return dao.listarTodos();
    }

    /**
     * Deleta fornecedor por id.
     */
    public void deletar(int id) {
        dao.deletar(id);
    }
}
