public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int len = A.length;
		
    if (X > len)  {
		
        return - 1;
			
    
		}
    BitSet isFilled = new BitSet(X);
		
    int jumped = 0;
		
    for (int i = 0;
		
    i < len;
		 i++)  {
		
        int x = A[i];
			
        if (x <= X)  {
			
            if (!isFilled.get(x - 1))  {
				
                isFilled.set(x - 1);
					
                jumped += 1;
					
                if (jumped == X)  {
					
                    return i;
						
                
					}
            
				}
        
			}
    
		}
    return - 1;
		

	}


}