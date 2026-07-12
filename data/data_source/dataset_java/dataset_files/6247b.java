public class GPTCloneBench  {

  public int solution (final int X, final int [] A)  {
	
    Set < Integer > occupiedPosition = new HashSet < Integer > ();
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        occupiedPosition.add (A[i]);
			
        if (occupiedPosition.size() == X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}