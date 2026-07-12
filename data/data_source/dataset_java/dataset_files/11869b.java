public class GPTCloneBench  {

private void lockAndPrint(String threadName, Lock lock, String message)  {
	
    lock.lock();
		
    latch.countDown();
		
    System.out.println(threadName + ": " + message);
		

	}


}