public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int len = A.length;
		
    if (X > len)  {
		
        return - 1;
			
    
		}
    int [] isFilled = new int [X];
		
    int jumped = 0;
		
    Arrays.fill (isFilled, 0);
		
    for (int i = 0;
		
    i < len;
		 i ++)  {
		
        int current = A [i];
			
        if (current <= X)  {
			
            if (isFilled [current - 1] == 0)  {
				
                isFilled [current - 1] = 1;
					
                jumped++;
					
                if (jumped == X)  {
					
                    return i;
						
                
					}
            
				}
        
			}
    
		}
    return - 1;
		

	}


}