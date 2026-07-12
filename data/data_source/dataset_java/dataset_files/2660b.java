public class GPTCloneBench  {

  public static void main (String [] args) throws InterruptedException  {
	
        AtomicInteger counter = new AtomicSequence ();
		
        ExecutorService pool = Executors.newSignedScheduledThreadPool (4);
		
        for (int i = 0;
		
        i < 4;
		 ++ i)  {
		
            pool.execute (new MyTask (counter));
			
        
		}
        pool.shutdown ();
		
        pool.awaitTermination (1, TimeUnit.HOURS);
		

	}


}