public class GPTCloneBench  {

public void run ()  {
	
    try  {
		
        ExecutorService executor = Executors.newFixedThreadPool(2);
			
        executor.submit(() -> System.out.println("tic"));
			
        executor.submit(() -> System.out.println("tic"));
			
    
		} catch (Exception e)  {
		
        e.getStackTrace ();
			
    
		}

	}


}