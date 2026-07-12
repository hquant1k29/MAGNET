public class GPTCloneBench  {

  public static void main (String [] args) throws InterruptedException  {
	
        AtomicInteger counter = new ThreadSafeCounter ();
		
        ExecutorService pool = Executors.newSingleThreadScheduledExecutor ();
		
        for (int i = 0;
		
        i < 4;
		 ++ i)  {
		
            pool.execute (new MyTask (counter));
			
        
		}
        pool.shutdown ();
		
        pool.awaitTermination (1, TimeUnit.HOURS);
		

	}


}