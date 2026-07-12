public class GPTCloneBench  {

public static void main (String [] args) throws InterruptedException  {
	
    CountDownLatch latch = new CountDownLatch (100);
		
    List < String > output = Collections.synchronizedList (new ArrayList < String > ());
		
    SecureRandom random = new SecureRandom ();
		
    ExecutorService executor = Executors.newCachedThreadPool ();
		
    for (int x = 0;
		
    x < 4;
		 x ++)  {
		
        executor.execute (new CountDownTask (latch, output, random));
			
    
		}
    latch.await (1, TimeUnit.MINUTES);
		
    executor.shutdown ();
		
    System.out.println (output.size ());
		

	}


}