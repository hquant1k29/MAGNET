public class GPTCloneBench  {

  public static void main (String [] args) throws InterruptedException  {
	
    PriorityQueue < Object > expensiveObjects = new PriorityQueue < > ();
		
    expensiveObjects.offer (new Object ());
		
    expensiveObjects.offer (new Object ());
		
    expensiveObjects.offer (new Object ());
		
    expensiveObjects.offer (new Object ());
		
    ExecutorService executorService = Executors.newFixedThreadPool (4);
		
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