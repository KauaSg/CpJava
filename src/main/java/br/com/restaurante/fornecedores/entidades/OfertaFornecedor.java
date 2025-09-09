package br.com.restaurante.fornecedores.entidades;

public class OfertaFornecedor {
    private Integer fornecedorId;
    private String codigoItem;
    private double preco;
    private int prazoDias;
    private int qtdMinima;

    public Integer getFornecedorId() {
        return fornecedorId;
    }

    public void setFornecedorId(Integer fornecedorId) {
        this.fornecedorId = fornecedorId;
    }

    public String getCodigoItem() {
        return codigoItem;
    }

    public void setCodigoItem(String codigoItem) {
        this.codigoItem = codigoItem;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getPrazoDias() {
        return prazoDias;
    }

    public void setPrazoDias(int prazoDias) {
        this.prazoDias = prazoDias;
    }

    public int getQtdMinima() {
        return qtdMinima;
    }

    public void setQtdMinima(int qtdMinima) {
        this.qtdMinima = qtdMinima;
    }

    @Override
    public String toString() {
        return "OfertaFornecedor{" +
                "fornecedorId=" + fornecedorId +
                ", codigoItem='" + codigoItem + '\'' +
                ", preco=" + preco +
                ", prazoDias=" + prazoDias +
                ", qtdMinima=" + qtdMinima +
                '}';
    }
}
