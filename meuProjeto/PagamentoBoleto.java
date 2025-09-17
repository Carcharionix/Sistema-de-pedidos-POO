package meuProjeto;
public class PagamentoBoleto implements IPagamento {
	private String codigoBarras;
	public boolean processarPagamento(double valor) {
		return valor < 1000;
	}
	PagamentoBoleto(String c){
		this.codigoBarras = c;
	}
}
