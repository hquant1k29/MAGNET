public class GPTCloneBench  {

public static void main(String[] args)  {
	
    ExecutorService executor = Executors.newCachedThreadPool();
		
    Tic tic = new Tic();
		
    Tac tac = new Tac();
		
    Toe toe = new Toe();
		
    executor.execute(tic);
		
    executor.execute(tac);
		
    executor.execute(toe);
		
    executor.shutdown();
		

	}


}