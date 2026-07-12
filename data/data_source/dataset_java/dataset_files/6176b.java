public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int len = A.length;
		
    int result = -1;
		 
    int [] isFilled = new int [X];
		
    int jumped = 0;
		
    if (X > len)  {
		 
        return -1;
			 
    
		} 
    for (int i=0;
		 i<len;
		 i++)  {
		
        int x = A[i];
			
        if (x<=X)  {
			
            if (isFilled[x-1] == 0)  {
				
                isFilled[x-1] = 1;
					
                jumped++;
					
                if (jumped == X)  {
					
                    result = i;
						
                    break;
						
                
					}
            
				}
        
			}
    
		}
    return result;
		

	}


}