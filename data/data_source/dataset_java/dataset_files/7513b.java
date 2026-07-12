public class GPTCloneBench  {

 void go()  {
	
	  try (Lock lock = new ReentrantLock())  {
		
	    lock.lock();
			
	    acquireUninterruptibly();
			
	    System.err.println(max - availablePermits());
			
	    go();
			
	  
		}

	}


}