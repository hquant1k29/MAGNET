public class GPTCloneBench  {

public static void main(String[] args) throws InterruptedException  {
	
    CyclicBarrier barrier = new CyclicBarrier (100);
		
    CopyOnWriteArrayList<String> cowa = new CopyOnWriteArrayList<String>();
		
    SplittableRandom sr = new SplittableRandom();
		
    ExecutorService es = Executors.newScheduledThreadPool(4);
		
    for (int i = 0;
		 i < 100;
		 i++)  {
		
      es.execute(new BarrierTask(barrier, cowa, sr));
			
    
		}
    es.shutdown();
		
    es.awaitTermination(1, TimeUnit.MINUTES);
		
    System.out.println(cowa.size());
		

	}


}