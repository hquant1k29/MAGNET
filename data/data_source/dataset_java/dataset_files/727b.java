public class GPTCloneBench  {

  public void run()  {
	
        System.out.println ("Launching thread...");
		
        try  {
		
            runnable.run();
			
            System.out.println ("Thread finished running");
			
        
		} catch (Throwable t)  {
		
            System.err.println ("Thread ended abruptly");
			
        
		}

	}


}