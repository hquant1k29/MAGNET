public class GPTCloneBench  {

 public static void main(String[] args) throws InterruptedException  {
	
    CountDownLatch theLatch = new CountDownLatch(20);
		
    List<String> output = Collections.synchronizedList(new ArrayList<String>());
		
    SecureRandom random = new SecureRandom();
		
    ExecutorService service = Executors.newCachedThreadPool();
		
    for (int i = 0;
		 i < 3;
		 i++)  {
		
        service.execute(new CountDownTask(theLatch, output, random));
			
    
		}
    theLatch.await(2, TimeUnit.SECONDS);
		
    service.shutdown();
		
    System.out.println(output.size());
		

	}


}