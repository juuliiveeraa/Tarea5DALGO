package algoritmos;

//escoge el vértice de mayor grado hasta que no queden ejes

public class Algoritmo2 {
	
	private int cantNodos;
	private int[] source;
	private int[] dest;
	
	public Algoritmo2(int cantNodos, int[] source, int[] dest) {
		this.cantNodos = cantNodos;
		this.source = source;
		this.dest = dest;
	}
	
	public boolean[] run() {
		boolean cubierto[] = new boolean[cantNodos];
		
		boolean fin = false; 
		
		while(!fin) {
			int[] grado = new int[cantNodos];
			
			for(int i = 0; i < source.length; i++) {
				if(!cubierto[source[i]] && !cubierto[dest[i]]) {
					grado[source[i]]++;
					grado[dest[i]]++;
				}
			}
			
			int best = 0; 
			
			for(int i = 0; i < cantNodos; i++) {
				if(grado[i] > grado[best]) {
					best = i;
				}
			}
			
			if(grado[best] == 0) {
				fin = true;
			}
			else {
				cubierto[best] = true;
			}
		}
		
		return cubierto;
	}
}
