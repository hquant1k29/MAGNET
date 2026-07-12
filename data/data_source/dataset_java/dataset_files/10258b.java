public class GPTCloneBench  {

 
public static void main(String[] args)  {
	
    AtomicIntegerArray counter = new AtomicIntegerArray(4);
		
    ExecutorService pool = Executors.newFixedThreadPool(4);
		
    for (int i = 0;
		 i < 4;
		 i++)  {
		
        pool.execute(new MyTask(counter, i));
			
    
		}
    pool.shutdown();
		

	}


}