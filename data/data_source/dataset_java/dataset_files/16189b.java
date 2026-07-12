public class GPTCloneBench  {

 void go()  {
	 
    acquireUninterruptibly ();
		
    int remain = max - availablePermits ();
		 
    System.err.println (String.format ( "There are %d more permits to acquire.", remain ));
		 
    release (remain);
		 
    go ();
		 

	}


}