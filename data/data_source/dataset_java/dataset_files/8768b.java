public class GPTCloneBench  {

 void go()  {
	
	  while(!Thread.holdsLock(this)) {
		
	    synchronized(this)  {
			
	      acquireUninterruptibly();
				
	      System.err.println(max - availablePermits());
				
	      go();
				
	    
			}
	  
		}

	}


}