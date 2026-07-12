public class GPTCloneBench  {

public static void main(String[] args)  {
	
    AtomicInteger counter = new AtomicInteger();
		
    ForkJoinPool pool = new ForkJoinPool(4);
		
    for (int i = 0;
		 i < 4;
		 i++)  {
		
        pool.execute(new MyTask(counter));
			
    
		}
    pool.shutdown();
		

	}


}