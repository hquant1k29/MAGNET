public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException  {
	
    BlockingQueue < Object > expensiveObjects = new ArrayBlockingQueue < > (4);
		
    expensiveObjects.put (new Object ());
		
    expensiveObjects.put (new Object ());
		
    expensiveObjects.put (new Object ());
		
    expensiveObjects.put (new Object ());
		
    ExecutorService executorService = Executors.newSingleThreadExecutor ();
		
    for (int i = 0;
		
    i < 4;
		 i ++)  {
		
        executorService.execute (new MyRunnable (expensiveObjects));
			
    
		}
    executorService.shutdown ();
		
    executorService.awaitTermination (5, TimeUnit.SECONDS);
		
    System.out.println ("Final: " + outputCount.get ());
		

	}


}