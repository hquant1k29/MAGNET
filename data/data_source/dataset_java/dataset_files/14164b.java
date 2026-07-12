public class GPTCloneBench  {

public static void main(String [] args) throws InterruptedException  {
	
    BlockingQueue<Object> preciousObjects=new DelayQueue<>();
		
    preciousObjects.put(new DelayedItem<>("Item", 5000));
		
    preciousObjects.put(new DelayedItem<>("Item", 5000));
		
    preciousObjects.put(new DelayedItem<>("Item", 5000));
		
    preciousObjects.put(new DelayedItem<>("Item", 5000));
		
    ExecutorService scheduler = Executors.newScheduledThreadPool(4);
		
    ((ScheduledExecutorService) scheduler).schedule(new MyRunnable(preciousObjects), 5000, TimeUnit.MILLISECONDS);
		
    scheduler.shutdown();
		
    scheduler.awaitTermination(Long.MAX_VALUE, TimeUnit.MILLISECONDS);
		
    System.out.println("Complete Count: "+outputCount.get());
		

	}


}