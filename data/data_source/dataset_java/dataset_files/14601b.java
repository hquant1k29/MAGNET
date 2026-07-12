public class GPTCloneBench  {

public static void main(String[] args)  {
	
    AtomicInteger counter = new AtomicInteger();
		
    ThreadPoolExecutor pool = (ThreadPoolExecutor) Executors.newFixedThreadPool(3);
		
    for (int i = 0;
		 i < 3;
		 i++)  {
		
        pool.execute(new MyTask(counter));
			
    
		}
    pool.shutdown();
		

	}


}