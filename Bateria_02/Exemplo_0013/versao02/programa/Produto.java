package programa;

public class Produto implements Comparable<Produto>{
	private String nome;
	private Double preco;
	private Integer quantidade;
	
	public Produto(String nome, double preco, int quantidade) {
		this.nome = nome;
		this.preco = preco;
		this.quantidade = quantidade;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	@Override
	public int compareTo(Produto outro) {
		int comNome = this.nome.compareToIgnoreCase(outro.nome);
	    
	    if (comNome != 0) {
	        return -comNome;
	    }
	    return -this.preco.compareTo(outro.preco);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("nome: ");
		sb.append(this.nome);
		sb.append(", ");
		sb.append("preco: ");
		sb.append(this.preco);
		sb.append(", ");
		sb.append("quantidade: ");
		sb.append(this.quantidade);
		return sb.toString();
	}
	
	
}
