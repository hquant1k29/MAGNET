public class GPTCloneBench  {

 public static void main (String [] args)  {
	for (int i = 0;
		 i < 9;
		 i++)  {
		
	    boolean isLoopKJBreaking = false;
				    for (int j = 0;
			 j < 9;
			 j++)  {
			
	      for (int k = 0;
				 k < 9;
				 k++)  {
				
		if (condition1)  {
					
		  System.out.println("Breaking from Loop K and J");
						
		  isLoopKJBreaking = true;
						
		  break;
						
		
					}
		if (condition2)  {
					
		  System.out.println("Breaking from Loop K, J and I");
						
		  break;
						
		
					}
	      
				}	      if (isLoopKJBreaking == true)  {
				
		break;
					
	      
				}
	    
			}
	  
		}
	  System.out.println("End of I , J , K");
		

	}


}