package meuProjeto;
public class SistemaPedidos {
	public static void main(String[] args) {
		ClientePF pessoa1 = new ClientePF("João Augusto", "joaoauugusto@gmail.com","314.144.124-00");
		Produto produto1 = new Produto("Mouse",50,115);
		Produto produto2 = new Produto("Teclado",80,220);
		Produto produto3 = new Produto("Mousepad",10,300);
		Produto produto4 = new Produto("MSI NVIDIA GTX 1650 VENTUS OC",800,270);
		Produto produto5 = new Produto("ASROCK AMD RADEON RX 6600",1500,400);
		
		
		Pedido pedido1 = new Pedido(pessoa1, new PagamentoCartaoCredito("1122334455667788"));
		pedido1.adicionarItem(new ItemPedido(produto2,1));
		pedido1.adicionarItem(new ItemPedido(produto1,1));
		pedido1.adicionarItem(new ItemPedido(produto3,2));
		boolean estado = pedido1.getPagamento().processarPagamento(pedido1.calcularTotal());
	    System.out.println("Resultado do pagamento: " + estado);
	    
		Pedido pedido2 = new Pedido(pessoa1, new PagamentoCartaoCredito("2233445566778899"));
		pedido1.adicionarItem(new ItemPedido(produto2,20));
		estado = pedido2.getPagamento().processarPagamento(pedido1.calcularTotal());
	    System.out.println("Resultado do pagamento: " + estado);

		Pedido pedido3 = new Pedido(pessoa1, new PagamentoBoleto("412412512566"));
		pedido3.adicionarItem(new ItemPedido(produto4,1));
		estado = pedido3.getPagamento().processarPagamento(pedido3.calcularTotal());
	    System.out.println("Resultado do pagamento: " + estado);
	    
		Pedido pedido4 = new Pedido(pessoa1, new PagamentoBoleto("491204102400"));
		pedido4.adicionarItem(new ItemPedido(produto5,1));
		estado = pedido4.getPagamento().processarPagamento(pedido4.calcularTotal());
	    System.out.println("Resultado do pagamento: " + estado);
	}
}
