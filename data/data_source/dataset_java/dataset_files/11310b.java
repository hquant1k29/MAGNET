public class GPTCloneBench  {

  public int solution (final int X, final int [] A)  {
	
    boolean [] positionsFilled = new boolean [X];
		
    int totalFilledPositions = 0;
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (positionsFilled[A[i] - 1] == false)  {
			
            positionsFilled[A[i] - 1] = true;
				
            totalFilledPositions++;
				
            if (totalFilledPositions == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}