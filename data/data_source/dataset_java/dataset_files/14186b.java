public class GPTCloneBench  {

 void go()  {
	 
    while (true)  {
		 
        acquireUninterruptibly();
			 
        int remain = max - availablePermits();
			 
        if (remain > 0)  {
			 
            System.err.println("Remaining permits: " + remain);
				 
            release(remain);
				 
        
			} 
    
		} 

	}


}