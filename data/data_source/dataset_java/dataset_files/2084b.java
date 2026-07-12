public class GPTCloneBench  {

  public static void main (String [] args) throws InterruptedException  {
	
    ConcurrentLinkedDeque < Object > expensiveObjects = new ConcurrentLinkedDeque < > ();
		
    expensiveObjects.add (new Object ());
		
    expensiveObjects.add (new Object ());
		
    expensiveObjects.add (new Object ());
		
    expensiveObjects.add (new Object ());
		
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