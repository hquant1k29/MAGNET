public class GPTCloneBench  {

public int solution (final int X, final int [] A)  {
	
    int emptyPosition = X;
		
    for (int i = 0;
		 i < A.length;
		 i ++)  {
		
        if (A[i] <= X && A[i] > 0)  {
			
            emptyPosition -= 1;
				
            if (emptyPosition == 0)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return - 1;
		

	}


}