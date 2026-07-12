public class GPTCloneBench  {

public static void main (String [] args)  {
	
    boolean done = false;
		
    for (int i = 0;
		 i < 9 && !done;
		 i++)  {
		
        for (int j = 0;
			 j < 9 && !done;
			 j++)  {
			
            for (int k = 0;
				 k < 9 && !done;
				 k++)  {
				
                if (condition1)  {
					
                    System.out.println ("Breaking from Loop K and J");
						
                    done = true;
						
                
					}
                if (condition2)  {
					
                    System.out.println ("Breaking from Loop K, J and I");
						
                    i = j = k = 10;
						
                    done = true;
						
                
					}
            
				}
        
			}
    
		}
    System.out.println ("End of I , J , K");
		

	}


}