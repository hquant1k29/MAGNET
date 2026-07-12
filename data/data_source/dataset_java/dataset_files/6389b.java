public class GPTCloneBench  {

 public static void main (String [] args)  {
	for (int i = 0;
		 i < 9;
		 i++)  {
		
	    for (int j = 0;
			 j < 9;
			 j++)  {
			
	      boolean isLoopKBreaking = false;
					      for (int k = 0;
				 k < 9;
				 k++)  {
				
		if (condition1)  {
					
		  System.out.println("Breaking from Loop K and J");
						
		  isLoopKBreaking = true;
						
		
					}
		if (condition2)  {
					
		  System.out.println("Breaking from Loop K, J and I");
						
		  isLoopKBreaking = true;
						
		
					}		if (isLoopKBreaking == true)  {
					
		  break;
						
		
					}
	      
				}	      if (isLoopKBreaking == true)  {
				
		break;
					
	      
				}
	    
			}
	  
		}
	  System.out.println("End of I , J , K");
		 

	}


}