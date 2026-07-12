public class GPTCloneBench  {

  public int solution (final int X, final int [] A)  {
	
    boolean [] positionsFilled = new boolean [X];
		
    Set < Integer > filledPositionSet = new HashSet < Integer > ();
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (positionsFilled[A[i] - 1] == false)  {
			
            positionsFilled[A[i] - 1] = true;
				
            filledPositionSet.add (A[i] - 1);
				
            if (filledPositionSet.size() == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}