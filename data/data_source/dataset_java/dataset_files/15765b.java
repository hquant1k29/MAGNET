public class GPTCloneBench  {

public static void main (String [] args)  {
	
    boolean breakAll = false;
		     
    iLoop:
    for (int i = 0;
		 i < 9;
		 i++)  {
		
        jLoop:
        for (int j = 0;
			 j < 9;
			 j++)  {
			
            kLoop:
            for (int k = 0;
				 k < 9;
				 k++)  {
				
                if (condition1)  {
					
                    System.out.println ("Breaking from Loop K and J");
						
                    break jLoop;
						
                
					}
                if (condition2)  {
					
                    System.out.println ("Breaking from Loop K, J and I");
						
                    breakAll = true;
						
                    break iLoop;
						
                
					}
            
				}
        
			}
        if (breakAll) break;
			
    
		}
    System.out.println ("End of I , J , K");
		

	}


}