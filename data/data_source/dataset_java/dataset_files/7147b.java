public class GPTCloneBench  {

public static void main(String[] args) throws InterruptedException  {
	
    AtomicInteger counter = new AtomicInteger();
		
    ExecutorService pool = Executors.newSingleThreadExecutor();
		
    IntStream.rangeClosed(1, 4).forEach(i -> pool.execute(new MyTask(counter)));
		
    pool.shutdown();
		
    pool.awaitTermination(1, TimeUnit.HOURS);
		

	}


}