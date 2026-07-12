public class GPTCloneBench  {

  public void run()  {
	
        System.out.println ("Initiating thread...");
		
        try  {
		
            runnable.run();
			
            System.out.println ("Thread has ended");
			
        
		} catch (Throwable t)  {
		
            System.err.println ("Thread terminated unexpectedly");
			
        
		}

	}


}