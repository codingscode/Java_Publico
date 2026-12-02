
package programa;

import java.util.ArrayList;
import java.util.HashMap;

public class Tut001 {
	
	
	public static ArrayList<Integer> divisores(Integer n) {
		ArrayList<Integer> divs = new ArrayList<>();
        
		if(n % 2 == 0 && n % 3 == 0){
			divs.add(n);
			divs.add(n/2);
			divs.add(n/3);
			
			for(int i=1;i<n/3;i++) {
				if(n%i==0){
					divs.add(i);
				}
			}
			return divs;
		}
		divs.add(n);
		for(int i=1;i<=n/2;i++) {
			if(n%i==0){
				divs.add(i);
			}
		}
		return divs;
	}
	
	public static boolean e_primo(int n) {
		int cont = 0;
		if(n == 1) return false;
		
		for(int i=1;i<=n/2;i++) {
			if(n%i==0){
				cont += 1;
			}
			if(cont > 1) return false; 
		}
		return true;
	}
	
	public static ArrayList<Integer> primos(Integer n) {
		ArrayList<Integer> prms = new ArrayList<>(); 
		
		ArrayList<Integer> divs = divisores(n);
		
		for(int cada : divs) {
			if(e_primo(cada)) {
				prms.add(cada);
			}
		}
		return prms;
	}
	
	public static int expoente(int n, int primo) {
		int e = 0;
		while(n % primo == 0){
			e += 1;
			n /= primo;
		}
		return e;
	}

	public static void main(String[] args) {
		long startTime = System.nanoTime();
		
		//5
				
		Integer numero = 54;
		
		System.out.println(numero);
		
		System.out.println("primos e seus expoentes:");
		
		ArrayList<Integer> primos1 = primos(numero);

		HashMap<Integer, Integer> priexps = new HashMap<>();
		
		for (int cada : primos1) {
			priexps.put(cada, expoente(numero,cada));
		}
		
		System.out.println(priexps);
		
		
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
54
primos e seus expoentes:
{2=1, 3=3}
--------------------------
tempo execução em ns: 598586



 
 
*/
