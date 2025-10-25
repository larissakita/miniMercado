package main;

import controller.MercadoController;
import model.Carrinho;
import service.GerenciadorDeEstoque;


public class Main {
    private static GerenciadorDeEstoque estoque;
    private static Carrinho carrinho;

    public static void main(String[] args) {
        estoque = new GerenciadorDeEstoque();
        carrinho = new Carrinho(estoque);

        cadastrarProdutos();

        MercadoController controller = new MercadoController(estoque, carrinho);
        controller.iniciarSistema();
    }


    private static void cadastrarProdutos() {
        estoque.cadastrarProduto("Arroz", 5.00, 10, "Alimentos");
        estoque.cadastrarProduto("Feijão", 8.50, 15, "Alimentos");
        estoque.cadastrarProduto("Óleo", 7.00, 8, "Alimentos");
        estoque.cadastrarProduto("Açúcar", 4.50, 12, "Alimentos");
        estoque.cadastrarProduto("Café", 9.00, 5, "Alimentos");
        estoque.cadastrarProduto("Sabão em Pó", 12.00, 6, "Limpeza");
    }
}