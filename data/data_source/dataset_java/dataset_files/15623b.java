public class GPTCloneBench  {

public static void main(String[] args)  {
	
    ExecutorService executor = Executors.newFixedThreadPool(3);
		
    executor.execute(new Tic());
		
    executor.execute(new Tac());
		
    executor.execute(new Toe());
		
    executor.shutdown();
		

	}


}