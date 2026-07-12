public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException  {
	
    BlockingQueue < Character > expensiveObjects = new LinkedTransferQueue < > ();
		
    expensiveObjects.put ('a');
		
    expensiveObjects.put ('b');
		
    expensiveObjects.put ('c');
		
    expensiveObjects.put ('d');
		
    ExecutorService executorService = Executors.newCachedThreadPool ();
		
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