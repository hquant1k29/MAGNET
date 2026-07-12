public class GPTCloneBench  {

  public int solution (final int X, final int [] A)  {
	
    int filledPositionsCounter = 0;
		
    boolean[] checkerArray = new boolean[X+1];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!checkerArray[A[i]])  {
			
            filledPositionsCounter++;
				
            checkerArray[A[i]] = true;
				
            if (filledPositionsCounter == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}