public class GPTCloneBench  {

public int solution (int Z, int [] C)  {
	
    int len = C.length;
		
    if (Z > len)  {
		
        return - 1;
			
    
		}
    int [] isFilled = new int [Z];
		
    int jumped = 0;
		
    Arrays.fill (isFilled, 0);
		
    for (int i = 0;
		
        i < len;
		 i ++)  {
		
        int z = C [i];
			
        if (z <= Z)  {
			
            if (isFilled [z - 1] == 0)  {
				
                isFilled [z - 1] = 1;
					
                jumped += 1;
					
                if (jumped == Z)  {
					
                    return i;
						
                
					}
            
				}
        
			}
    
		}
    return - 1;
		

	}


}