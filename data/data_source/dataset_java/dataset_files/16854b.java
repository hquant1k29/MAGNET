public class GPTCloneBench  {

 
public static void main(String[] args)  {
	
    AtomicReference<String> counter = new AtomicReference<>();
		
    ExecutorService pool = Executors.newFixedThreadPool(2);
		
    for (int i = 0;
		 i < 2;
		 i++)  {
		
        pool.execute(new MyTask(counter));
			
    
		}
    pool.shutdown();
		

	}


}