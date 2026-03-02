package controller;

public class ContagemDigitosController {
	public ContagemDigitosController() {
		super();
	}
	
	public int contagem(int a) {
		// condição de parada
		if(a <= 9) {
			return 1;
		}
		
		// remove o último digito e soma 1
		else {
			return 1 + contagem(a / 10);
		}
	}
}
