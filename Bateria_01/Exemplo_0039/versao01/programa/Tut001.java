
package programa;




@FunctionalInterface
interface Callback {
    void aoConcluir(String resultado);
}


public class Tut001 {
	
	public static void executarTarefa(Callback callback) {
        String dados = "Processo finalizado";
        callback.aoConcluir(dados);
    }

	
	public static void main(String[] args) {
		long startTime = System.nanoTime();

        
		executarTarefa(resultado -> {
			System.out.println("Callback recebeu: ");
			System.out.println(resultado);
		});
		
		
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
Callback recebeu: 
Processo finalizado
--------------------------
tempo execução em ns: 8623019






 
 
*/
