package model;

public class Produto {
    private int codigo;
    private String nome;
    private double preco;
    private int quantidadeEstoque;
    private String categoria;

    public Produto(int codigo, String nome, double preco, int quantidadeEstoque,String categoria){
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
        this.categoria = categoria;
    }

    public boolean estaDisponivel(){
        return quantidadeEstoque>0;
     }


    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return  String.format("Código: %d | Nome: %s | Preço: R$ %.2f | Estoque: %d | Categoria: %s",
                codigo, nome, preco, quantidadeEstoque, categoria);
    }
}
