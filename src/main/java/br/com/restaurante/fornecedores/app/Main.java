package br.com.restaurante.fornecedores.app;

import br.com.restaurante.fornecedores.dao.FornecedorDAO;
import br.com.restaurante.fornecedores.dao.impl.FornecedorJdbcDAO;
import br.com.restaurante.fornecedores.entidades.Fornecedor;
import br.com.restaurante.fornecedores.exception.FornecedorException;
import br.com.restaurante.fornecedores.service.FornecedorService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // instância do DAO (usa ConexaoBD internamente)
        FornecedorDAO dao = new FornecedorJdbcDAO();
        FornecedorService service = new FornecedorService(dao);

        // 1) tentar cadastrar um fornecedor (exemplo)
        Fornecedor novo = new Fornecedor();
        novo.setNome("Fornecedor de Teste LTDA");
        novo.setCnpj("12345678000299"); // troque para um CNPJ válido/único no seu BD
        novo.setEmail("contato@teste.com");
        novo.setTelefone("11999990000");
        novo.setCategoria("Alimentos");
        novo.setNota(4.5);

        try {
            service.cadastrar(novo);
            System.out.println("Fornecedor cadastrado com sucesso: " + novo.getCnpj());
        } catch (FornecedorException fe) {
            System.err.println("Erro ao cadastrar: " + fe.getMessage());
        } catch (RuntimeException re) {
            System.err.println("Erro inesperado: " + re.getMessage());
            re.printStackTrace();
        }

        // 2) listar todos (pode ser vazio)
        List<Fornecedor> todos = service.listarTodos();
        System.out.println("Fornecedores existentes:");
        todos.forEach(System.out::println);

        // 3) buscar por CNPJ (caso não exista, a exception será lançada)
        String cnpjBusca = "00000000000000"; // CNPJ que provavelmente não existe para disparar a exceção
        try {
            Fornecedor f = service.buscarPorCnpjOuErro(cnpjBusca);
            System.out.println("Fornecedor encontrado: " + f);
        } catch (FornecedorException fe) {
            System.err.println("Busca: " + fe.getMessage());
        }

        // 4) demonstração de delete (apenas exemplo)
        // service.deletar(1);
    }
}
