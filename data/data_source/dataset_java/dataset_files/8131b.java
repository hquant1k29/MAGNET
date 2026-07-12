public class GPTCloneBench  {

public void run ()  {
	
    String threadName = Thread.currentThread().getName();
		
    first.lock();
		
    System.out.println(threadName + " has taken the first lock");
		
    try  {
		
        latch.countDown();
			
        latch.await();
			
        first.unlock();
			
        second.lock();
			
        System.out.println(threadName + " has taken the second lock");
			
    
		} catch(InterruptedException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}