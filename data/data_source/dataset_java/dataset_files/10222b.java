public class GPTCloneBench  {

 
public static void main(String[] args)  {
	
    ConcurrentMap<Integer, String> counter = new ConcurrentHashMap<>();
		
    ExecutorService pool = Executors.newCachedThreadPool();
		
    for (int i = 0;
		 i < 10;
		 i++)  {
		
        pool.execute(new MyTask(counter, i));
			
    
		}
    pool.shutdown();
		

	}


}