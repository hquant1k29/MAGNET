public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException  {
	
    AtomicInteger counter = new AtomicInteger ();
		
    ExecutorService pool = Executors.newFixedThreadPool (4);
		
    for (int i = 0;
		
    i < 4;
		 ++ i)  {
		
        pool.execute (new MyTask (counter));
			
    
		}    while (!pool.isTerminated())  {
		
        pool.shutdown ();
			
        try  {
			
            pool.awaitTermination (1, TimeUnit.HOURS);
				
        
			} catch (InterruptedException e)  {
			
            System.err.println(e);
				
        
			}
    
		}

	}


}