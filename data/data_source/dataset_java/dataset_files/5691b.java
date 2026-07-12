public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException  {
	
    BlockingQueue < Object > expensiveObjects = new LinkedBlockingQueue < > ();
		
    expensiveObjects.offer (new Object ());
		
    expensiveObjects.offer (Object1);
		
    expensiveObjects.offer (Object2);
		
    expensiveObjects.offer (Object3);
		
    ExecutorService executorService = Executors.newFixedThreadPool (4);
		
    for (int i = 0;
		
    i < 4;
		 i ++)  {
		
        executorService.execute (new MyRunnable (expensiveObjects));
			
    
		}
    executorService.shutdown ();
		
    executorService.awaitTermination (6, TimeUnit.SECONDS);
		
    System.out.println ("Final output: " + outputCount.get ());
		

	}


}