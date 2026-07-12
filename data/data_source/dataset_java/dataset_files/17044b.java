public class GPTCloneBench  {

public static void main(String[] args)  {
	
    AtomicMarkableReference<Integer> counter = new AtomicMarkableReference<>(0, false);
		
    ExecutorService pool = Executors.newFixedThreadPool(4);
		
    for (int i = 0;
		 i < 4;
		 i++)  {
		
        pool.execute(new MyTask(counter));
			
    
		}
    pool.shutdown();
		

	}


}