public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int i, j, k;
		
    boolean breakFlag = false;
		
    for (i = 0;
		 i < 9;
		 i++)  {
		
        for (j = 0;
			 j < 9;
			 j++)  {
			
            for (k = 0;
				 k < 9;
				 k++)  {
				
                if (condition1)  {
					
                    System.out.println ("Breaking from Loop K and J");
						
                    breakFlag = true;
						
                    break;
						
                
					}
                if (condition2)  {
					
                    System.out.println ("Breaking from Loop K, J and I");
						
                    i = j = k = 10;
						
                    break;
						
                
					}
            
				}
            if (breakFlag) break;
				
        
			}
        if (breakFlag) break;
			
    
		}
    System.out.println ("End of I , J , K");
		

	}


}