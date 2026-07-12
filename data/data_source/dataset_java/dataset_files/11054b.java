public class GPTCloneBench  {

  public int solution (final int X, final int [] A)  {
	
    int[] occupiedPositions = new int[X];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        occupiedPositions[A[i] - 1] = 1;
			
        int j;
			
        for (j = 0;
			 j < X;
			 j++)  {
			
            if (occupiedPositions[j] == 0)  {
				
                break;
					
            
				}
        
			}
        if (j == X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}