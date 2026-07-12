public class GPTCloneBench  {

  public static void main (String [] args) throws InterruptedException  {
	
    AtomicInteger counter = new AtomicInteger ();
		
    ExecutorService pool = Executors.newScheduledThreadPool (1);
		
    for (int i = 0;
		
    i < 4;
		 ++ i)  {
		
        pool.execute (new MyTask (counter));
			
    
		}
    pool.shutdown ();
		
    pool.awaitTermination (30, TimeUnit.SECONDS);
		

	}


}