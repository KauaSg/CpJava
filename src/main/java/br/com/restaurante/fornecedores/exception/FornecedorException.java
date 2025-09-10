package br.com.restaurante.fornecedores.exception;

/**
 * Exceção de domínio para operações relacionadas a Fornecedor.
 * Extende RuntimeException (unchecked) para não obrigar throws no código chamador.
 */
public class FornecedorException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public FornecedorException() {
        super();
    }

    public FornecedorException(String message) {
        super(message);
    }

    public FornecedorException(String message, Throwable cause) {
        super(message, cause);
    }

    public FornecedorException(Throwable cause) {
        super(cause);
    }

    // Fábrica de mensagens para padronizar
    public static FornecedorException naoEncontradoPorCnpj(String cnpj) {
        return new FornecedorException("Fornecedor não encontrado com CNPJ: " + cnpj);
    }

    public static FornecedorException jaExistePorCnpj(String cnpj) {
        return new FornecedorException("Já existe fornecedor cadastrado com CNPJ: " + cnpj);
    }
}
