public class GPTCloneBench  {

  void go()  {
	 
    acquireUninterruptibly();
		 
    long remain = max - availablePermits();
		 
    System.err.println("Remaining permits: " + remain);
		 
    release(remain);
		 
    go();
		 

	}


}