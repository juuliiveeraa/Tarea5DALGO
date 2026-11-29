package algoritmos;

import java.util.Random;

//20 iteraciones y se queda con la mejor (random)

public class Algoritmo3 {
	
	private int cantNodos;
	private int[] source;
	private int[] dest;
	
	public Algoritmo3(int cantNodos, int[] source, int[] dest) {
		this.cantNodos = cantNodos;
		this.source = source;
		this.dest = dest;
	}
	
	public boolean[] run() {
		Random rand = new Random();
		boolean[] best = null;
		int bestSize = 0;
		
		for (int i = 0; i < 20; i++) { //iteraciones
			boolean[] cubierto = new boolean[cantNodos];	
			
			int[] orden = new int[source.length];
			
			for(int j = 0; j < orden.length; j++) {
				orden[j] = j;
			}
			
			for(int j = (orden.length - 1); j > 0; j--) {
				
				int k = rand.nextInt(j+1);
				
				int temp = orden[j];
				orden[j] = orden[k];
				orden[k] = temp;
			}
			
			int size = 0; 
			
			for(int n = 0; n < orden.length; n++) {
				int u = source[orden[n]];
				int v = dest[orden[n]];
				
				if(!cubierto[u] && !cubierto[v]) {
					if(rand.nextBoolean()) {
						cubierto[u] = true;
					}
					else {
						cubierto[v] = true;
					}
					size++;
				}
			}
			
			if(best == null || size < bestSize) {
				best = cubierto;
				bestSize = size; 
			}
		}
		
		return best;
	}
}
