public class GPTCloneBench  {

  public void run()  {
	
        System.out.println ("Initiating thread...");
		
        try  {
		
            runnable.run();
			
            System.out.println ("Thread terminating");
			
        
		} catch (Throwable t)  {
		
            System.err.println ("Thread terminated abruptly");
			
        
		}

	}


}