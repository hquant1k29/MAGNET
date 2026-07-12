public class GPTCloneBench  {

public int solution (final int X, final int [] A)  {
	
    int emptyPositionIndex = -1;
		
    for (int i = 0;
		
    i <= X;
		 i ++)  {
		
        for(int j = 0;
			 j < A.length;
			 j++)
         {
			
            if(A[j] == i)
             {
				
                emptyPositionIndex = j;
					
                break;
					
            
				}
        
			}
    
		}
    return emptyPositionIndex;
		

	}


}