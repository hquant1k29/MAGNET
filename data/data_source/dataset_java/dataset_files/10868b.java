public class GPTCloneBench  {

 void go()  {
	 
    acquireUninterruptibly ();
		
    int remain = max - availablePermits ();
		 
    System.err.println (String.format ( "There are %d remaining permits.", remain ));
		 
    release (remain);
		 
    go ();
		 

	}


}