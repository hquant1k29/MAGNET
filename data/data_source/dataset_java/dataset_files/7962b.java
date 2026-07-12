public class GPTCloneBench  {

 public void run ()  {
	
            try  {
		
                Thread t = new Thread(() ->  {
			
                    try  {
				
                        printThreads("Daemon Thread printing");
					
                    
				} catch (Exception e)  {
				
                    
				}
                
			});
			
                t.start();
			
                try  {
			
                    t.sleep(10000);
				
                
			} catch (InterruptedException ie)  {
			
                
			}
            
		} finally  {
		
                System.out.println("finally");
			
            
		}

	}


}