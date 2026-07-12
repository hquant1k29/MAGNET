public class GPTCloneBench  {

  public static void main (String [] args) throws InterruptedException  {
	
    AtomicLong counter = new AtomicLong ();
		
    ExecutorService pool = Executors.newCachedThreadPool ();
		
    for (int i = 0;
		
    i < 4;
		 ++ i)  {
		
        pool.execute (new MyTask (counter));
			
    
		}
    pool.shutdown ();
		
    pool.awaitTermination (10, TimeUnit.MINUTES);
		

	}


}