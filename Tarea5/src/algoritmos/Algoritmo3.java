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
	}
}
