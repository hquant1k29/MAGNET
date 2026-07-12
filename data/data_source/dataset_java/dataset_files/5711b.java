public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException  {
	
    BlockingQueue < Object > expensiveObjects = new LinkedBlockingQueue < > ();
		
    expensiveObjects.add (Object1);
		
    expensiveObjects.add (Object2);
		
    expensiveObjects.add (Object3);
		
    expensiveObjects.add (Object4);
		
    ExecutorService executorService = Executors.newFixedThreadPool (4);
		
    for (int i = 0;
		
    i < 4;
		 i ++)  {
		
        executorService.execute (new MyRunnable (expensiveObjects));
			
    
		}
    executorService.shutdown ();
		
    executorService.awaitTermination (5, TimeUnit.SECONDS);
		
    System.out.println ("Final answer: " + outputCount.get ());
		

	}


}