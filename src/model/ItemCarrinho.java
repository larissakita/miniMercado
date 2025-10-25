package model;

public class ItemCarrinho {
    private Produto produto;
    private int quantidadeProduto;

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public int getQuantidadeProduto() {
        return quantidadeProduto;
    }

    public void setQuantidadeProduto(int quantidadeProduto) {
        this.quantidadeProduto = quantidadeProduto;
    }

    public ItemCarrinho(Produto produto, int quantidadeProduto) {
        this.produto = produto;
        this.quantidadeProduto = quantidadeProduto;
    }

    public double calcularSubtotal(){
        return produto.getPreco() * quantidadeProduto;
    }

    public void aumentarQuantidade(int quantidade){
        quantidadeProduto = quantidadeProduto+quantidade;

    };

    public void diminuirQuantidade(int quantidade){
        if (quantidade <= quantidadeProduto) {
            quantidadeProduto = quantidadeProduto - quantidade;
        } else {
            System.out.println("Erro: Quantidade no carrinho insuficiente");
        }
        }
    };
