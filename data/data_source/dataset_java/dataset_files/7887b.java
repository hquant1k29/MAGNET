public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int len = A.length;
		
    boolean[] isFilled = new boolean[X];
		
    if (X > len)  {
		
        return -1;
			
    
		}
    int jumped = 0;
		
    int[] uniqueValues = new int[X];
		
    int numOfUniqueValues = 0;
		
    for (int i = 0;
		 i < len;
		 i++)  {
		
        int x = A[i];
			
        if (x > X)  {
			
            continue;
				
        
			}
        if (!isFilled[x - 1])  {
			
            isFilled[x - 1] = true;
				
            uniqueValues[numOfUniqueValues] = x;
				
            numOfUniqueValues++;
				
            jumped += 1;
				
            if (jumped == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}