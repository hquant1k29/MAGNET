public class GPTCloneBench  {

  public void run()  {
	
        System.out.println ("Activating thread...");
		
        try  {
		
            runnable.run();
			
            System.out.println ("Thread completed");
			
        
		} catch (Throwable t)  {
		
            System.err.println ("Thread ended abruptly");
			
        
		}

	}


}