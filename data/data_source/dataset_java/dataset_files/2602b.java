public class GPTCloneBench  {

 void go()  {
	
	  if (LockSupport.tryAcquire(this))  {
		
	    acquireUninterruptibly();
			
	    System.err.println(max - availablePermits());
			
	    go();
			
	  
		}

	}


}