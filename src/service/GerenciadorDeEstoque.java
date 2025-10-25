    package service;

    import exception.EstoqueInsuficienteException;
    import exception.ProdutoNaoEncontradoException;
    import model.Produto;

    import java.util.HashMap;
    import java.util.Map;

    public class GerenciadorDeEstoque {
        private Map<Integer, Produto> produtos;
        private int proximoCodigo = 1;

        public GerenciadorDeEstoque() {
            this.produtos = new HashMap<>();
        }
            public void cadastrarProduto(String nome, double preco, int estoque, String categoria){
                Produto novoProduto = new Produto(proximoCodigo, nome, preco, estoque, categoria);
                produtos.put(proximoCodigo,novoProduto);
                proximoCodigo++;
            }

            public Produto buscarProduto(int codigo){
                return produtos.get(codigo);
            }

            public void listarProdutos(){
            for(Produto produto:produtos.values()){
                System.out.println(produto);
            }
        }
        public void diminuirEstoque(int codigo, int quantidade) throws EstoqueInsuficienteException,ProdutoNaoEncontradoException {
            Produto produto = produtos.get(codigo);

            if (produto == null) {
                throw new ProdutoNaoEncontradoException("Produto com o código" + codigo + " não encontrado");

            }
            if (quantidade <= 0) {
                throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
            }
            if (quantidade > produto.getQuantidadeEstoque()) {
                throw new EstoqueInsuficienteException("Estoque insuficiente do produto");

            }
            produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() - quantidade);
        }




        public void aumentarEstoque(int codigo, int quantidade) throws ProdutoNaoEncontradoException{
            Produto produto = produtos.get(codigo);
            if (produto == null) {
                throw new ProdutoNaoEncontradoException("Produto com o código " + codigo+" não encontrado");

            }
            if (quantidade <= 0){
                throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
            }
                produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() + quantidade);
            }



            public boolean produtoExiste(int codigo){
            return produtos.containsKey(codigo);
            }

            public boolean removerProduto(int codigo){
            if (produtos.containsKey(codigo)) {
                produtos.remove(codigo);
                return true;
            }
                return false;
            }

            public void atualizarEstoque(int codigo, int novaQuantidade){
            Produto produto = produtos.get(codigo);
            if (produto!= null){
                produto.setQuantidadeEstoque(novaQuantidade);
                }
            }

            public void produtosDisponiveis(){
                for(Produto produto:produtos.values()){
                   if(produto.estaDisponivel()){
                       System.out.println(produto);
                   }
                }
            }

            public int getQuantidadeEstoque(int codigo){
            Produto produto = produtos.get(codigo);
            return (produto!= null) ? produto.getQuantidadeEstoque() : 0;
            }

            public void atualizarPreco(int codigo, double novoPreco){
            Produto produto = produtos.get(codigo);
                if (produto!= null){
                    produto.setPreco(novoPreco);
                }
        }
    }



