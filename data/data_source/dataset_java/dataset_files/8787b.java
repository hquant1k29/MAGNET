public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException  {
	
    BlockingQueue < Boolean > expensiveObjects = new LinkedBlockingDeque < > ();
		
    expensiveObjects.put (true);
		
    expensiveObjects.put (false);
		
    expensiveObjects.put (true);
		
    expensiveObjects.put (false);
		
    ExecutorService executorService = Executors.newFixedThreadPool (4);
		
    for (int i = 0;
		 i < 4;
		 i++)  {
		
        executorService.execute (new MyRunnable (expensiveObjects));
			
    
		}
    executorService.shutdown ();
		
    executorService.awaitTermination (5, TimeUnit.SECONDS);
		
    System.out.println ("Final: " + outputCount.get ());
		

	}


}