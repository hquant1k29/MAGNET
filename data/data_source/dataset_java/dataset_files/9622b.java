public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int len = A.length;
		
    if (X > len)  {
		
        return - 1;
			
    
		}
    int [] isFilled = new int [X];
		
    for (int i = X - 1;
		 i >= 0;
		 i--)  {
		
        if (A [i] <= X)  {
			
            isFilled[A[i] - 1] = 1;
				
        
			}
    
		}
    for (int i = 0;
		 i < len;
		 i++)  {
		
        if (isFilled[i] == 0)  {
			
            return -1;
				
        
			}
    
		}
    return X - 1;
		

	}


}