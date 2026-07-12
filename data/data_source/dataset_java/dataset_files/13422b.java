public class GPTCloneBench  {

  public int solution (final int X, final int [] A)  {
	
    boolean[] presentPositions = new boolean[X+1];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        presentPositions[A[i]] = true;
			
        int j;
			
        for (j = 1;
			 j <= X;
			 j++)  {
			
            if (!presentPositions[j])  {
				
                break;
					
            
				}
        
			}
        if (j > X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}