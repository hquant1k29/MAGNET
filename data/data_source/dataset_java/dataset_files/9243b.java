public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException  {
	
    BlockingQueue < String > expensiveObjects = new DelayQueue < > ();
		
    expensiveObjects.put ("foo");
		
    expensiveObjects.put ("bar");
		
    expensiveObjects.put ("baz");
		
    expensiveObjects.put ("quux");
		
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