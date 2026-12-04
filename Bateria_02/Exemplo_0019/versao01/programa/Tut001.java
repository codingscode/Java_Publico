
package programa;

import java.util.ArrayList;
import java.util.List;

public class Tut001 {

	public static void main(String[] args) {
		long startTime = System.nanoTime();
		
		//19
		List<Integer> numeros = new ArrayList<>(List.of(4,5,6,10,9,12,7,14));
		
		System.out.println(numeros);
		
		numeros.removeIf(n -> n % 3 == 0);
		System.out.println(numeros);
		
		numeros.replaceAll(n -> n % 2 == 0 ? n + 1 : n);
		System.out.println(numeros);
		
		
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
[4, 5, 6, 10, 9, 12, 7, 14]
[4, 5, 10, 7, 14]
[5, 5, 11, 7, 15]
--------------------------
tempo execução em ns: 9352690





 
 
*/
