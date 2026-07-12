public class GPTCloneBench  {

  public void run()  {
	
        System.out.println ("Executing thread...");
		
        try  {
		
            runnable.run();
			
            System.out.println ("Thread is finished executing");
			
        
		} catch (Throwable t)  {
		
            System.err.println ("Thread ended unexpectedly");
			
        
		}

	}


}