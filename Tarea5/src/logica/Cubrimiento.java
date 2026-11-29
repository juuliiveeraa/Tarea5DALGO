package logica;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Cubrimiento {
	
	public static void main(String [] args) throws Exception {
		
		String algo = args[0];
		String file = args[1];
		
		ArrayList<Integer> sourceList = new ArrayList<Integer>();
		ArrayList<Integer> destList = new ArrayList<Integer>();
		
		BufferedReader br = new BufferedReader(new FileReader(file));
		String line = br.readLine();
		
		while(line != null) {
			if(!line.trim().equals(" ")) {
				String[] partes = line.split("\t");
				
				int source = Integer.parseInt(partes[0]);
				sourceList.add(source);
				int dest = Integer.parseInt(partes[1]);
				destList.add(dest);
				
				line = br.readLine();
			}
			
			br.close();
		}
	}
	
}
