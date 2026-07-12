public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException  {
	
    AtomicInteger counter = new AtomicInteger ();
		
    ExecutorService pool = Executors.newFixedThreadPool (4);
		
    for (int i = 0;
		
    i < 4;
		 ++ i)  {
		
        pool.execute (() ->  {
			
            try  {
				
                new MyTask (counter).run();
					
            
				} catch (Exception e)  {
				
                e.printStackTrace();
					
            
				}
        
			});
			
    
		}
    pool.shutdown ();
		
    pool.awaitTermination (1, TimeUnit.HOURS);
		

	}


}