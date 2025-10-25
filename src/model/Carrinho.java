package model;

import exception.EstoqueInsuficienteException;
import exception.ProdutoNaoEncontradoException;
import service.GerenciadorDeEstoque;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Carrinho {
    List<ItemCarrinho> itens = new ArrayList<>();
    LocalDate dataCriacao;
    private GerenciadorDeEstoque gerenciadorEstoque;

    public Carrinho(GerenciadorDeEstoque gerenciadorEstoque) {
        this.gerenciadorEstoque = gerenciadorEstoque;
        this.dataCriacao = LocalDate.now();
    }

    public boolean adicionarItem(Produto produto, int quantidade) throws EstoqueInsuficienteException, ProdutoNaoEncontradoException {
              gerenciadorEstoque.diminuirEstoque(produto.getCodigo(), quantidade);

              for(ItemCarrinho item:itens){
                  if(item.getProduto().getCodigo() == produto.getCodigo()){
                      item.aumentarQuantidade(quantidade);
                      return true;
                  }
              }
              ItemCarrinho novoItem = new ItemCarrinho(produto,quantidade);
              itens.add(novoItem);
              return true;
    }

    public void removerItem(int codigoProduto, int quantidade) throws ProdutoNaoEncontradoException, IllegalArgumentException{
        Iterator<ItemCarrinho> iterator = itens.iterator();
        while (iterator.hasNext()) {
            ItemCarrinho item = iterator.next();
            if (item.getProduto().getCodigo() == codigoProduto) {
                if (quantidade > item.getQuantidadeProduto()) {
                    throw new IllegalArgumentException("A quantidade a ser removida é maior que a quantidade do carrinho");
                }
                item.diminuirQuantidade(quantidade);
                gerenciadorEstoque.aumentarEstoque(codigoProduto, quantidade);

                if (item.getQuantidadeProduto() == 0) {
                    iterator.remove();
                }
                return;
            }
        }
        throw new ProdutoNaoEncontradoException("Produto não encontrado no carrinho.");
    }


    public double calcularTotal() {
        double total = 0;
        for (ItemCarrinho item : itens) {
            total += item.calcularSubtotal();
        }
        return total;
    }

    public boolean carrinhoVazio() {
        return itens.isEmpty();
    }

    public void esvaziarCarrinho() {
        itens.clear();
    }

    public boolean finalizarCompra() {
        if (carrinhoVazio()) {
            System.out.println("Carrinho vazio, não é possível finalizar compra");
            return false;
        }

        System.out.println("=== COMPRA FINALIZADA ===");
        System.out.println("Data: " + dataCriacao);
        System.out.println("Itens comprados:");
        for (ItemCarrinho item : itens) {
            System.out.println(" - " + item.getProduto().getNome() + " x " + item.getQuantidadeProduto() +
                    " - R$ " + item.calcularSubtotal());
        }
        System.out.println("Total: R$ " + calcularTotal());
        itens.clear();
        return true;

    }


    public GerenciadorDeEstoque getGerenciadorEstoque() {
        return gerenciadorEstoque;
    }

    public void setGerenciadorEstoque(GerenciadorDeEstoque gerenciadorEstoque) {
        this.gerenciadorEstoque = gerenciadorEstoque;
    }

    public List<ItemCarrinho> getItens() {
        return itens;
    }


}