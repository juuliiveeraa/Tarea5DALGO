package algoritmos;

//prueba con backtracking

public class Algoritmo4 {
	
	private int cantNodos;
	private int[] source;
	private int[] dest;
	private boolean[] bestSol;
	private int bestSize;
	private boolean[] actual;
	
	public Algoritmo4(int cantNodos, int[] source, int[] dest) {
		this.cantNodos = cantNodos;
		this.source = source;
		this.dest = dest;
	}
	
	private int count(boolean[] c) {
		int t = 0;
		
		for(int i = 0; i < c.length; i++) {
			if(c[i]) {
				t++;
			}
		}
		return t;
	}
	
	public boolean[] run() {
		boolean[] sol1 = new Algoritmo1(cantNodos, source, dest).run();
		boolean[] sol2 = new Algoritmo2(cantNodos, source, dest).run();
		
		if(count(sol1) < count(sol2)) {
			bestSol = sol1;
		}
		else {
			bestSol = sol2;
		}
		
		bestSize = count(bestSol);
		
		actual = new boolean[cantNodos];
		explore(0,0);
		
		return bestSol;
	}
	
	private void explore(int i, int size) {
		
		if(size >= bestSize) {
			return;
		}
		
		if(i == cantNodos) {
			for(int k = 0; k < source.length; k++) {
				if(!actual[source[k]] && !actual[dest[k]]) {
					return;
				}
			}
			
			bestSize = size; 
			bestSol = actual.clone();
			return;
		}
		
		//op 1 el vértice i entra al cubrimiento
		actual[i] = true;
		explore(i+1, size+1);
		actual[i] = false;
		
		//op2 no entra unless...
		boolean sera = true;
		
		for(int k = 0; k < source.length; k++) {
			int u = source[k];
			int v = dest[k];
			
			if(u == i && v < i && !actual[v]) {
				sera = false;
			}
			if(v == i && u < i && !actual[u]) {
				sera = false;
			}
		}
		
		if(sera) {
			explore(i+1, size);
		}
		
	}
}
