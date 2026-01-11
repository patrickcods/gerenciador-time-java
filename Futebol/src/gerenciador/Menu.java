package gerenciador;

import java.util.Scanner;

public class Menu {
	 private Scanner scanner;
	 private Time time;
	 
public Menu (Time time) {
	 this.time = time;
     this.scanner = new Scanner(System.in);
}

public void exibirMenu() {
    System.out.println("\n=== GERENCIADOR DE TIME ===");
    System.out.println("1 - Cadastrar jogador");
    System.out.println("2 - Listar elenco");
    System.out.println("3 - Escalar titular");
    System.out.println("4 - Listar titulares");
    System.out.println("5 - Remover titular");
    System.out.println("0 - Sair");
    System.out.print("Escolha uma opção: ");
}
	 
public void iniciar(){
	int opcao;


do {
    exibirMenu();
    opcao = scanner.nextInt();
    
switch (opcao){

case 1:
	cadastrarJogador();
	break;
	
case 2:
	time.listarElenco();
	break;
	
case 3:
    System.out.print("Digite o número da camisa do jogador: ");
    int numero = scanner.nextInt();
    time.escalarTitular(numero);
    break;
    
case 4:
    time.listarTitulares();
    break;
case 5:
	System.out.print("Número da camisa: ");
	int num = scanner.nextInt();
	time.removerTitular(num);
	break;
    
case 0:
    System.out.println("Encerrando sistema...");
    scanner.close();
    break;
    
default:
    System.out.println("Opção inválida!");
}
} while (opcao != 0);
}



private void cadastrarJogador() {

    scanner.nextLine(); // Para limpar o buffer

    System.out.print("Nome do jogador: ");
    String nome = scanner.nextLine();

    System.out.print("Posição: ");
    String posicao = scanner.nextLine();

    System.out.print("Idade: ");
    int idade = scanner.nextInt();

    System.out.print("Número da camisa: ");
    int numeroCamisa = scanner.nextInt();

    System.out.print("Overall (0 a 100): ");
    int overall = scanner.nextInt();
    if (overall < 0 || overall > 100) {
        System.out.println("Overall inválido. Cadastro cancelado.");
        return;
    }
    Jogador jogador = new Jogador(nome, posicao, idade, numeroCamisa, overall);

    boolean sucesso = time.adicionarJogador(jogador);

    if (sucesso) {
        System.out.println("Jogador cadastrado com sucesso!");
}
}
}
