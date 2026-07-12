public class GPTCloneBench  {

 public static void main (String [] args)  {
	int i, j, k;
			for (i = 0;
		 i < 9;
		 ++i)  {
		
	  outerLoop:
	  for (j = 0;
			 j < 9;
			 ++j)  {
			
	    innerLoop:
	    for (k = 0;
				 k < 9;
				 ++k)  {
				
	      if (condition1)  {
					
		System.out.println("Breaking from Loop K and J");
						
		break outerLoop;
						
	      
					}
	      if (condition2)  {
					
		System.out.println("Breaking from Loop K, J and I");
						
		break innerLoop;
						
	      
					}
	    
				}
	  
			}
	
		}
	System.out.println("end of I , J , K");
		

	}


}