public class GPTCloneBench  {

public void run ()  {
	
    try  {
		
         while (true)  {
			
            Object expensiveObject = expensiveObjects.take ();
				
            String output = task ();
				
            if (output != null)  {
				
                 int counter = outputCount.getAndIncrement ();
					
                 System.out.println (counter);
					
                 if (counter >= 100)  {
					
                    break;
						
                 
					}
            
				}
            expensiveObjects.put (expensiveObject);
				
        
			}
    
		} catch (InterruptedException e)  {
		
        System.out.println ("Error!");
			
    
		}

	}


}