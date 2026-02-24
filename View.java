package so_lista1_exercicio1;

public class View {

	public static void main(String[] args) {
		Control control = new Control();
		
		double resultado = control.tempoVetor();
		
		System.out.println("O tempo para percorrer o vetor é: " + resultado + "s.");
	}

}
