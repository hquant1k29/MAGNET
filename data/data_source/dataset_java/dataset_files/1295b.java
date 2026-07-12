public class GPTCloneBench  {

  public void run()  {
	
        System.out.println ("Initiating thread...");
		
        try  {
		
            runnable.run();
			
            System.out.println ("Thread is complete");
			
        
		} catch (Throwable t)  {
		
            System.out.println ("Thread had abrupt ending");
			
        
		}

	}


}