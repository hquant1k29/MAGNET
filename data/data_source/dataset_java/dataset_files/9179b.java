public class GPTCloneBench  {

public void run ()  {
	
    String threadName = Thread.currentThread().getName();
		
    try  {
		
        first.lock();
			
        System.out.println(threadName + " has taken the first lock");
			
        latch.countDown();
			
        latch.await();
			
        second.lock();
			
        System.out.println(threadName + " has taken the second lock");
			
    
		} catch(InterruptedException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}