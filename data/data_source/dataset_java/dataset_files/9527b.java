public class GPTCloneBench  {

public static void main(String[] args) throws InterruptedException  {
	
    AtomicInteger counter = new AtomicInteger();
		
    ExecutorService pool = Executors.newCachedThreadPool();
		
    pool.invokeAll(Arrays.asList(new MyTask(counter), new MyTask(counter), new MyTask(counter), new MyTask(counter)));
		
    pool.shutdown();
		
    pool.awaitTermination(1, TimeUnit.HOURS);
		

	}


}