
package programa;

import java.util.HashMap;

public class Tut001 {
	
	
	public static int[] divisores(int n) {
		int tam = 0;
		if(n % 2 == 0 && n % 3 == 0){
			for(int i=1; i<=n/3;i++) {
				if(n%i==0) {
					tam += 1;
				}
			}
			tam += 2;
		}
		else {
			for(int i=1; i<=n/2;i++) {
				if(n%i==0) {
					tam += 1;
				}
			}
			tam += 1;
		}
		int[] divs = new int[tam];
		int index = 0;
		if(n % 2 == 0 && n % 3 == 0){
			divs[0] = n;
			divs[1] = n/2;
			divs[2] = n/3;
			index += 3;
			
			for(int i=1;i<n/3;i++) {
				if(n%i==0){
					divs[index] = i;
					index += 1;
				}
			}
			
			return divs;
		}
		divs[0] = n;
		index += 1;
			
		for(int i=1;i<=n/2;i++) {
			if(n%i==0){
				divs[index] = i;
				index += 1;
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
	
	public static int[] primos(int n) {
		int tam = 0;
		int[] divs = divisores(n);
		
		for(int cada : divs) {
			if(e_primo(cada)) {
				tam += 1;
			}
		}
		
		int[] prms = new int[tam];
		int index = 0;
		for(int cada : divs) {
			if(e_primo(cada)) {
				prms[index] = cada;
				index += 1;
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
				
		int numero = 54;
		
		System.out.println(numero);
		
		System.out.println("primos e seus expoentes:");
		
		int[] primos1 = primos(numero);
		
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
tempo execução em ns: 519738





 
 
*/
