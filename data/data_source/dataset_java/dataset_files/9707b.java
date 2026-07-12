public class GPTCloneBench  {

public int solution (final int X, final int [] A)  {
	
    int emptyPositionIndex = -1;
		
    
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (A[i] <= X)  {
			
            emptyPositionIndex = i;
				
            break;
				
        
			}
    
		}
    return emptyPositionIndex;
		

	}


}