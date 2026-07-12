public class GPTCloneBench  {

  public int solution (final int X, final int [] A)  {
	
    int[] takenPositions = new int[X];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        takenPositions[A[i] - 1]++;
			
        int j;
			
        for (j = 0;
			 j < X;
			 j++)  {
			
            if (takenPositions[j] == 0)  {
				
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