public class GPTCloneBench  {

public static void main (String [] args)  {
	
    for (int i = 0;
		
    i < 9;
		 i ++)  {
		
        for (int j = 0;
			
        j < 9;
			 j ++)  {
			
            for (int k = 0;
				
            k < 9;
				 k ++)  {
				
                if (condition1)  {
					
                    System.out.println ("Breaking from Loop K and J");
						
                    break;
						
                
					}
                if (condition2)  {
					
                    System.out.println ("Breaking from Loop K, J and I");
						
                    break;
						
                
					}
            
				}
        
			}
    
		}
    System.out.println ("End of I , J , K");
		

	}


}