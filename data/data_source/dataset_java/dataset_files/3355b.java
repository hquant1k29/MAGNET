public class GPTCloneBench  {

 public void run() {
	
    String threadName = Thread.currentThread().getName();
		
    latch.countDown();
		
    Lock lock = new ReentrantLock();
		
    lock.lock();
		
    try  {
		
        System.out.println(threadName + ": locked first lock");
			
        latch.await();
			
        System.out.println(threadName + ": attempting to lock second lock");
			
        first.lock();
			
        System.out.println(threadName + ": never reached");
			
    
		} catch (InterruptedException e)  {
		
        throw new RuntimeException(e);
			
    
		}

	}


}