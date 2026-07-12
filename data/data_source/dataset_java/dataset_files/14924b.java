public class GPTCloneBench  {

public void run ()  {
	
    Object expensiveUnit;
		
    String output;
		
    int oppCounts=0;
		
    while (oppCounts <= 100)  {
		 
        try  {
			
            expensiveUnit = expensiveUnits.take ();
				
            output = operation ();
				
            expensiveUnits.put (expensiveUnit);
				
            if (output != null) 
                System.out.println (counts++);
				
        
			} 
        catch (InterruptedException e)  {
			 System.out.println ("Error!");
				 
			}
    
		}

	}


}