package meuProjeto;

public class ItemPedido {
	private Produto produto;
	private int quantidade;
	ItemPedido(Produto p, int q){
		this.produto = p;
		this.quantidade = q;
	}
	public double getSubtotal() {
		return produto.preco*quantidade;
	}
	public Produto getProduto() {
		return this.produto;
	}

	public int getQuantidade() {
		return this.quantidade;
	}
}
