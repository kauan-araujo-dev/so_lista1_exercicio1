package so_lista1_exercicio1;

public class Control {
	public double tempoVetor() {
		int[] vet = new int[1000];
		
		double tempoInicial = System.nanoTime() * Math.pow(10, 9); 
		for(int pos : vet) {
			
		}
		double tempoFinal = System.nanoTime() * Math.pow(10, 9); 
		double tempo = tempoFinal - tempoInicial;
		
		return tempo;
	}
}
