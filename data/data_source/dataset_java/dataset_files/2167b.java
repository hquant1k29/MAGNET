public class GPTCloneBench  {

  public void run()  {
	
        System.out.println ("Begining thread...");
		
        try  {
		
            runnable.run();
			
            System.out.println ("Thread Finished successfully");
			
        
		} catch (Throwable t)  {
		
            System.err.println ("Thread stopped unexpectedly");
			
        
		}

	}


}