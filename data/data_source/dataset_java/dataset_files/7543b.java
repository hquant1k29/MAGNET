public class GPTCloneBench  {

public static void main(String[] args) throws InterruptedException  {
	
    AtomicInteger counter = new AtomicInteger();
		
    ExecutorService pool = Executors.newFixedThreadPool(4);
		
    Stream.generate(() -> new MyTask(counter)).limit(4).forEach(pool::execute);
		
    pool.shutdown();
		
    pool.awaitTermination(1, TimeUnit.HOURS);
		

	}


}