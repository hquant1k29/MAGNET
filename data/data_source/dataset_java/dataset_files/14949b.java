public class GPTCloneBench  {

private void performLocking(String threadName, Lock lock, String message)  {
	
    lock.lock();
		
    latch.countDown();
		
    System.out.println(threadName + ": " + message);
		

	}


}