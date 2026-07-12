public class GPTCloneBench  {

  public int solution (final int X, final int [] A)  {
	
    boolean[] fullPositions = new boolean[X];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] < X + 1)  {
			
            fullPositions[A[i] - 1] = true;
				
            int j;
				
            for (j = 0;
				 j < X;
				 j++)  {
				
                if (!fullPositions[j])  {
					
                    break;
						
                
					}
            
				}
            if (j == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}