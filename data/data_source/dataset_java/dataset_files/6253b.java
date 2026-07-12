public class GPTCloneBench  {

public static void main(String[] args) throws InterruptedException  {
	
    AtomicInteger counter = new AtomicInteger();
		
    ExecutorService pool = Executors.newFixedThreadPool(4);
		
    pool.execute(() -> IntStream.rangeClosed(1,4).forEach(i -> new MyTask(counter).run()));
		
    pool.shutdown();
		
    pool.awaitTermination(1, TimeUnit.HOURS);
		

	}


}