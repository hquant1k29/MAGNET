public class GPTCloneBench  {

  public void run ()  {
	
            try  {
		
                printThreads ("Daemon Thread printing");
			
            
		} catch (Exception e)  {
		
            
		} finally  {
		
                try  {
			
                    Thread.sleep(10000);
				
                
			} catch (InterruptedException ie) {
			
                
			}
                System.out.println ("finally");
			
            
		}

	}


}