public class GPTCloneBench  {

public int solution (int Y, int [] C)  {
	
    int len = C.length;
		
    if (Y > len)  {
		
        return - 1;
			
    
		}
    int [] isFilled = new int [Y];
		
    int jumped = 0;
		
    Arrays.fill (isFilled, 0);
		
    for (int i = 0;
		
    i < len;
		 i ++)  {
		
        int y = C [i];
			
        if (y <= Y)  {
			
            if (isFilled [y - 1] == 0)  {
				
                isFilled [y - 1] = 1;
					
                jumped += 1;
					
                if (jumped == Y)  {
					
                    return i;
						
                
					}
            
				}
        
			}
    
		}
    return - 1;
		

	}


}