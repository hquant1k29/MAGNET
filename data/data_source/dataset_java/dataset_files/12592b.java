public class GPTCloneBench  {

 void go()  {
	 
    acquireUninterruptibly();
		 
    while(availablePermits() < max)  {
		 
        release(1);
			 
    
		} 
    System.err.println("Remaining permits: " + (max - availablePermits()));
		 
    go();
		 

	}


}