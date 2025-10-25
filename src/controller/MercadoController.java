package controller;

import exception.EstoqueInsuficienteException;
import exception.ProdutoNaoEncontradoException;
import model.Carrinho;
import model.ItemCarrinho;
import model.Produto;
import service.GerenciadorDeEstoque;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MercadoController {
    private final GerenciadorDeEstoque estoque;
    private final Carrinho carrinho;
    private final Scanner scanner;

    public MercadoController(GerenciadorDeEstoque estoque, Carrinho carrinho){
        this.estoque = estoque;
        this.carrinho = carrinho;
        this.scanner= new Scanner(System.in);
    }

    public void iniciarSistema() {
        int opcao;
        do {
            try {
                exibirMenu();
                opcao = scanner.nextInt();
                scanner.nextLine(); // limpa buffer

                switch (opcao) {
                    case 1 -> listarProdutos();
                    case 2 -> comprarProduto();
                    case 3 -> verCarrinho();
                    case 4 -> removerDoCarrinho();
                    case 5 -> finalizarCompra();
                    case 6 -> System.out.println("Saindo do sistema...");
                    default -> System.out.println("Opção inválida! Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Digite apenas números para as opções!");
                scanner.nextLine();
                opcao = 0;
            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
                opcao = 0;
            }
        } while (opcao != 6);
    }


    private void exibirMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("          🏪 MERCADINHO");
        System.out.println("=".repeat(40));
        System.out.println("1. Ver produtos disponíveis");
        System.out.println("2. Comprar produtos");
        System.out.println("3. Ver carrinho");
        System.out.println("4. Remover item do carrinho");
        System.out.println("5. Finalizar compra");
        System.out.println("6. Sair");
        System.out.println("=".repeat(40));
        System.out.print("Escolha uma opção: ");
    }



    private void  listarProdutos() {
        System.out.println("\n=== PRODUTOS CADASTRADOS ===");
        estoque.listarProdutos();
    }

    public void comprarProduto() {
        try {
            System.out.println("==== COMPRAR PRODUTOS ====");
            listarProdutos();

            System.out.print("Digite o código do produto: ");
            int codigo = scanner.nextInt();

            System.out.print("Digite a quantidade: ");
            int quantidade = scanner.nextInt();
            scanner.nextLine();

            Produto produto = estoque.buscarProduto(codigo);
            if (produto != null) {
                boolean adicionado = carrinho.adicionarItem(produto, quantidade);
                if (adicionado) {
                    System.out.println("Produto adicionado com sucesso!");
                }
            } else {
                System.out.println("Produto não encontrado.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Erro: Digite apenas números para código e quantidade!");
            scanner.nextLine();
        } catch (EstoqueInsuficienteException | ProdutoNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void removerDoCarrinho() {
        try {
            System.out.println("==== REMOVER DO CARRINHO ====");
            if (carrinho.carrinhoVazio()) {
                System.out.println("Carrinho vazio");
                return;
            }

            System.out.print("Digite o código do produto a ser removido: ");
            int codigo = scanner.nextInt();

            System.out.print("Digite a quantidade: ");
            int quantidade = scanner.nextInt();
            scanner.nextLine();

            carrinho.removerItem(codigo, quantidade);
        } catch (InputMismatchException e) {
            System.out.println("Erro: Digite apenas números para código e quantidade!");
            scanner.nextLine();

        }
        catch (ProdutoNaoEncontradoException | IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void verCarrinho() {
        System.out.println("==== SEU CARRINHO ====");
        if (carrinho.carrinhoVazio()) {
            System.out.println("Carrinho vazio");
        } else {
            for (ItemCarrinho item : carrinho.getItens()) {
                System.out.printf(" - %s x %d - R$ %.2f (Subtotal: R$ %.2f)%n",
                        item.getProduto().getNome(),
                        item.getQuantidadeProduto(),
                        item.getProduto().getPreco(),
                        item.calcularSubtotal());
            }
            System.out.printf("Total: R$ %.2f%n", carrinho.calcularTotal());
        }
    }

    private void finalizarCompra() {
        System.out.println("==== FINALIZAR COMPRA ====");
        boolean sucesso = carrinho.finalizarCompra();
        if (sucesso) {
            System.out.println("Compra finalizada com sucesso! O carrinho foi esvaziado.");
        } else {
            System.out.println("Não foi possível finalizar a compra. Carrinho vazio.");
        }
    }

}
