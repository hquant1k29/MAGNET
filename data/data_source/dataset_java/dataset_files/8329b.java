public class GPTCloneBench  {

public static void main(String[] args) throws InterruptedException  {
	
    AtomicInteger counter = new AtomicInteger();
		
    ThreadPoolExecutor pool = (ThreadPoolExecutor) Executors.newFixedThreadPool(4);
		
    for (int i = 0;
		 i < 4;
		 i++)  {
		
        pool.submit(new MyTask(counter));
			
    
		}
    pool.shutdown();
		
    pool.awaitTermination(1, TimeUnit.HOURS);
		

	}


}