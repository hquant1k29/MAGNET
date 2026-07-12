public class GPTCloneBench  {

 
public static void main(String[] args)  {
	
    AtomicBoolean counter = new AtomicBoolean(true);
		
    ExecutorService pool = Executors.newFixedThreadPool(6);
		
    for (int i = 0;
		 i < 6;
		 i++)  {
		
        pool.execute(new MyTask(counter));
			
    
		}
    pool.shutdown();
		

	}


}