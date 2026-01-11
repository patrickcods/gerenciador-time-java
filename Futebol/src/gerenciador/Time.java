package gerenciador;
import java.util.ArrayList;
import java.util.List;


public class Time {
	private String nomeTime;
	private List<Jogador> elenco;
	private List<Jogador> titulares;
	
	public Time(String nomeTime) {
        this.nomeTime = nomeTime;
        this.elenco = new ArrayList<>();
        this.titulares = new ArrayList<>();
    }
	
	public boolean adicionarJogador(Jogador jogador) {
	    for (Jogador j : elenco) {
	        if (j.getNumeroCamisa() == jogador.getNumeroCamisa()) {
	            System.out.println("Já existe um jogador com essa camisa.");
	            return false;
	        }
	    }
	    elenco.add(jogador);
	    return true;
	}

public void listarElenco(){
	for (Jogador j : elenco) {
		System.out.println("--------------------");
		j.exibirDados();
		System.out.println("--------------------");
	}
}

public void escalarTitular(int numeroCamisa) {
	if (titulares.size() >= 11) {
        System.out.println("O time já possui 11 titulares.");
        return;
	}
	for ( Jogador j : titulares) {
		if (j.getNumeroCamisa() == numeroCamisa) {
            System.out.println("Jogador já está escalado como titular.");
            return;
        }
	}
	for (Jogador j : elenco) {
        if (j.getNumeroCamisa() == numeroCamisa) {
        	if (j.estaApto()) {
                titulares.add(j);
                System.out.println("Jogador escalado como titular!");
            } else {
                System.out.println("Jogador não está apto para ser titular.");
            }
            return;
        }
}
    System.out.println("Jogador não encontrado no elenco.");
}

public void listarTitulares() {
	for (Jogador j : titulares){
		System.out.println("--------------------");
		j.exibirDados();
		System.out.println("--------------------");
	}
}

public void removerTitular(int numeroCamisa) {
    for (Jogador j : titulares) {
        if (j.getNumeroCamisa() == numeroCamisa) {
            titulares.remove(j);
            System.out.println("Jogador removido dos titulares.");
            return;
        }
    }
    System.out.println("Jogador não encontrado entre os titulares.");
}
public double calcularOverallMedio() {
	
	if (titulares.isEmpty()) {
		return 0.0;
	}
	int soma = 0;
	for (Jogador j : titulares) {
	soma += j.getOverall();
	}
	return (double) soma / titulares.size();
	}

}
