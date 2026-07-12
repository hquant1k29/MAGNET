public class GPTCloneBench  {

  public static void main (String [] args) throws InterruptedException  {
	
    BlockingDeque < Object > expensiveObjects = new LinkedBlockingDeque<>(4);
		
    expensiveObjects.addLast (new Object ());
		
    expensiveObjects.addLast (new Object ());
		
    expensiveObjects.addLast (new Object ());
		
    expensiveObjects.addLast (new Object ());
		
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