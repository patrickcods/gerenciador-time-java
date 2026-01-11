package gerenciador;

public class Main {

	public static void main(String[] args) {

		Time time = new Time ("Meu time");
		Menu menu = new Menu(time);
		menu.iniciar();
	}
}
