public class GPTCloneBench  {

  void go()  {
	
   synchronized(this)  {
		
      acquireUninterruptibly();
			
      System.err.println(max - availablePermits());
			
      go();
			
   
		}

	}


}