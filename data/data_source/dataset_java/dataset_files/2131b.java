public class GPTCloneBench  {

  public static void main (String [] args) throws InterruptedException  {
	
    AtomicInteger counter = new AtomicInteger ();
		
    ExecutorService pool = Executors.newWorkStealingPool ();
		
    for (int i = 0;
		
    i < 4;
		 ++ i)  {
		
        pool.execute (new MyTask (counter));
			
    
		}
    pool.shutdown ();
		
    pool.awaitTermination (5, TimeUnit.HOURS);
		

	}


}