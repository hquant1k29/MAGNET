public class GPTCloneBench  {

public static void main(String[] args)  {
	
    ExecutorService executor = Executors.newSingleThreadExecutor();
		
    try  {
		
        executor.submit(new Tic());
			
        executor.submit(new Tac());
			
        executor.submit(new Toe());
			
    
		} finally  {
		
        executor.shutdown();
			
    
		}

	}


}