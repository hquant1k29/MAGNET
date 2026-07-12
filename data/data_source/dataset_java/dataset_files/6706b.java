public class GPTCloneBench  {

  public int solution (final int X, final int [] A)  {
	
    Set < Integer > filledPositionSet = new LinkedHashSet < Integer > ();
		
    int positionsNeededFilled = X;
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (!filledPositionSet.contains (A[i]))  {
			
            filledPositionSet.add (A[i]);
				
            positionsNeededFilled--;
				
            if (positionsNeededFilled == 0)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}