public class GPTCloneBench  {

  public void run ()  {
	
    synchronized (list)  {
		
        while (list.size() > 0)  {
			
            if (list.isEmpty ())  {
				
                System.out.println ("Consumer is waiting");
					
                try  {
					
                    list.wait ();
						
                
					} catch (InterruptedException ex)  {
					
                    ex.printStackTrace ();
						
                
					}
            
				}
            int k = list.remove (0);
				
            System.out.println ("consume=" + k);
				
            list.notify ();
				            try  {
				
                Thread.sleep (500);
					
            
				} catch (InterruptedException ex)  {
				
                ex.printStackTrace ();
					
            
				}
        
			}
    
		}

	}


}