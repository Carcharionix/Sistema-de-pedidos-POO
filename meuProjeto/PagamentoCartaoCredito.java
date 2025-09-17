package meuProjeto;

public class PagamentoCartaoCredito implements IPagamento {
	private String numeroCartao;
	public boolean processarPagamento(double valor) {
		return valor < 200;
	}
	PagamentoCartaoCredito(String n){
		this.numeroCartao = n;
	}
}
