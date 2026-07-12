public class GPTCloneBench  {

public static void main(String[] args) throws InterruptedException  {
	
    BlockingQueue<Object> expensiveObjects = new LinkedBlockingQueue<>();
		
    expensiveObjects.put(new Object());
		
    expensiveObjects.put(new Object());
		
    expensiveObjects.put(new Object());
		
    expensiveObjects.put(new Object());
		
    for (int i = 0;
		 i < 4;
		 i++)  {
		
        MyRunnable mr = new MyRunnable(expensiveObjects);
			
        mr.run();
			
    
		}
    System.out.println("Final: " + outputCount.get());
		

	}


}