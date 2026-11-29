package algoritmos;

//escoge un eje, mete los dos vértices, y sigue con los ejes que no quedaron cubiertos

public class Algoritmo1 {
	private int cantNodos;
	private int[] source;
	private int[] dest;
	
	public Algoritmo1(int cantNodos, int[] source, int[] dest) {
		this.cantNodos = cantNodos;
		this.source = source;
		this.dest = dest;
	}
	
	public boolean[] run() {
		boolean[] cubierto = new boolean[cantNodos];
		
		for(int i = 0; i < source.length; i++) {
			if(!cubierto[source[i]] && !cubierto[dest[i]]) {
				 cubierto[source[i]] = true;
				 cubierto[dest[i]] = true;
			}
		}
		
		return cubierto;
	}
}
