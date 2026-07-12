public class GPTCloneBench  {

  public void run()  {
	
        System.out.println ("Initializing thread...");
		
        try  {
		
            runnable.run();
			
            System.out.println ("Thread finished");
			
        
		} catch (Exception e)  {
		
            System.err.println ("Thread crashed");
			
        
		}

	}


}