package gerenciador;

public class Jogador {
	private String nome;
	private String posicao;
	private int numeroCamisa;
	private int idade;
	private int overall;
	
    public Jogador(String nome, String posicao, int idade, int numeroCamisa, int overall) {
        this.nome = nome;
        this.posicao = posicao;
        this.idade = idade;
        this.numeroCamisa = numeroCamisa;
        this.overall = overall;
    }

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getPosicao() {
		return posicao;
	}

	public void setPosicao(String posicao) {
		this.posicao = posicao;
	}

	public int getNumeroCamisa() {
		return numeroCamisa;
	}

	public void setNumeroCamisa(int numeroCamisa) {
		this.numeroCamisa = numeroCamisa;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public int getOverall() {
		return overall;
	}

	public void setOverall(int overall) {
		this.overall = overall;
	}
	
	public void exibirDados() {
	System.out.println("Nome: " + nome);
	System.out.println("Posição: " + posicao);
	System.out.println("Idade: " + idade);
	System.out.println("Número da camisa: " + numeroCamisa);
	System.out.println("Overall: " + overall);
	}
	
	public boolean estaApto() {
	    if (overall >= 60) {
	        System.out.println("Jogador apto para jogar.");
	        return true;
	    } else {
	        System.out.println("Jogador não está apto para jogar.");
	        return false;
	    }
	}
}
