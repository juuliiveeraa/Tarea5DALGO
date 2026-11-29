package logica;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

import algoritmos.*;

public class Cubrimiento {
	
	public static void main(String [] args) throws Exception {
		
		String algo = args[0];
		String file = args[1];
		
		ArrayList<Integer> sourceList = new ArrayList<Integer>();
		ArrayList<Integer> destList = new ArrayList<Integer>();
		
		BufferedReader br = new BufferedReader(new FileReader(file));
		String line = br.readLine();
		
		while(line != null) {
			String[] partes = line.split("\t");
				
			int source = Integer.parseInt(partes[0]);
			sourceList.add(source);
			int dest = Integer.parseInt(partes[1]);
			destList.add(dest);
				
			line = br.readLine();
		}
		
		br.close();
		
		int max = 0;
		
		for(int i = 0; i < sourceList.size(); i++) {
			if(sourceList.get(i) > max) {
				max = sourceList.get(i);
			}
			if(destList.get(i) > max) {
				max = destList.get(i);
			}
		}
		
		int cantNodos = max + 1;
		int numEjes = sourceList.size();
		
		int[] source = new int[numEjes];
		int[] dest = new int[numEjes];
		
		for(int i = 0; i < numEjes; i++) {
			source[i] = sourceList.get(i);
			dest[i] = destList.get(i);
		}
		
		boolean[] cubrimiento = null;
		
		//tiempo de ejecucion
		
		long startTime = System.currentTimeMillis();
		
		//seleccion algoritmo
		
		if(algo.equals("1")) {
			Algoritmo1 alg = new Algoritmo1(cantNodos, source, dest);
			cubrimiento = alg.run();
		}
		
	}
	
}
