public class GPTCloneBench  {

private void executeStage(ReentrantLock lock, String message)  {
	
    try  {
		
        lock.lock();
			
        latch.countDown();
			
        System.out.println(Thread.currentThread().getName() + ": " + message);
			
        latch.await();
			
    
		} catch (InterruptedException e)  {
		
        throw new RuntimeException (e);
			
    
		}

	}


}