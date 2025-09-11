package controller;
import Model.PilhaInt;
public class ConverteController {

	    public ConverteController() {
	        super();
	    }

	    public String decToBin(int decimal) throws Exception {
	        PilhaInt pilha = new PilhaInt();

	        // Divisões sucessivas por 2, empilhando os restos
	        while (decimal > 0) {
	            int resto = decimal % 2;
	            pilha.push(resto);
	            decimal = decimal / 2;
	        }

	        // Desempilhar e concatenar
	        StringBuilder binario = new StringBuilder();
	        while (!pilha.isEmpty()) {
	            binario.append(pilha.pop());
	        }

	        return binario.toString();
	    }
}

