public class GPTCloneBench  {

  public void run()  {
	
        System.out.println ("Starting thread...");
		
        try  {
		
            runnable.run();
			
            System.out.println ("Thread has finished");
			
        
		} catch (Throwable t)  {
		
            System.err.println ("Thread finished abnormally");
			
        
		}

	}


}