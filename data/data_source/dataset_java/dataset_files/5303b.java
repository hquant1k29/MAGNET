public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException  {
	
    AtomicInteger counter = new AtomicInteger ();
		
    ExecutorService pool = Executors.newFixedThreadPool (6);
		
    for (int i = 0;
		
    i < 6;
		 ++ i)  {
		
        pool.execute (new MyTask (counter));
			
    
		}
    pool.shutdown ();
		
    pool.awaitTermination (1, TimeUnit.HOURS);
		

	}


}