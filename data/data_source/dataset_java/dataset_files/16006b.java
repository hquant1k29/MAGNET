public class GPTCloneBench  {

 
public static void main(String[] args)  {
	
    AtomicInteger counter = new AtomicInteger();
		
    ExecutorService pool = Executors.newWorkStealingPool();
		
    for (int i = 0;
		 i < 8;
		 i++)  {
		
        pool.execute(new MyTask(counter));
			
    
		}
    pool.shutdown();
		

	}


}