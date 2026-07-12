public class GPTCloneBench  {

 void go()  {
	 
    acquireUninterruptibly ();
		
    int remain = max - availablePermits ();
		 
    String message = String.format ( "There are %d remaining permits.", remain );
		 
    System.err.println(message);
		 
    release (remain);
		 
    go ();
		 

	}


}