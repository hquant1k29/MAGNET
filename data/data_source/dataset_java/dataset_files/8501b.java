public class GPTCloneBench  {

public static void main(String[] args) throws InterruptedException  {
	
    CountDownLatch latch = new CountDownLatch (100);
		
    ArrayList<String> list = new ArrayList<String>();
		
    Random randomGenerator = new Random();
		
    ExecutorService threadPool = Executors.newFixedThreadPool (4);
		
    for (int i = 0;
		 i < 100;
		 i++)  {
		
      threadPool.execute (new CountDownTask (latch, list, randomGenerator));
			
    
		}
    threadPool.shutdown ();
		
    threadPool.awaitTermination(1, TimeUnit.MINUTES);
		
    System.out.println (list.size ());
		

	}


}