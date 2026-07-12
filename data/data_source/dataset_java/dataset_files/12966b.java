public class GPTCloneBench  {

 void go()  {
	
	  ReentrantLock lock = new ReentrantLock();
		
	  lock.lock();
		
	  try  {
		
	    acquireUninterruptibly();
			
	    System.err.println(max - availablePermits());
			
	    go();
			
	  
		} finally  {
		
	    lock.unlock();
			
	  
		}

	}


}