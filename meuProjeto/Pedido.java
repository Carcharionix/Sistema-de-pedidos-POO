package meuProjeto;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
	private LocalDate data;
	private Cliente cliente;
	private List<ItemPedido> itens;
	private IPagamento metodoPagamento;
	Pedido(Cliente c, IPagamento m){
		this.data = LocalDate.now();
		this.itens = new ArrayList<>();
		this.cliente = c;
		this.metodoPagamento = m;
	}
	public void adicionarItem(ItemPedido i) {
		this.itens.add(i);
	}
	public double calcularTotal() {
		double total = 0.0;
		for (ItemPedido i : this.itens) {
			total += i.getSubtotal();
		}
		return total;
	}
	public IPagamento getPagamento() {
		return this.metodoPagamento;
	}
}
