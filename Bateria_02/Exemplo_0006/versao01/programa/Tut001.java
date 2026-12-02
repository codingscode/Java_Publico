
package programa;

import java.util.Arrays;

public class Tut001 {
	
	// se par, some +2
	static void modificar(int[] lista) {
		for(int i=0; i<lista.length;i++) {
			if(lista[i] % 2 == 0){
				lista[i] += 2;
			}
		}
	}

	public static void main(String[] args) {
		long startTime = System.nanoTime();
		
		//6
		StringBuilder sb = new StringBuilder();
				
		int[] numeros = {9, 3, 2, 8, 5};
		
		sb.append(Arrays.toString(numeros));
		sb.append("\n");
		
		modificar(numeros);
			
		sb.append(Arrays.toString(numeros));
		
		System.out.println(sb.toString());

		System.out.println("--------------------------");
		// Your code here
		long endTime = System.nanoTime(); // total time in nanoseconds
		long duration = (endTime - startTime);

		// milliseconds
		System.out.print("tempo execução em ns: ");
		System.out.println(duration);
	}

}

/*
[9, 3, 2, 8, 5]
[9, 3, 4, 10, 5]
--------------------------
tempo execução em ns: 451744




 
 
*/
