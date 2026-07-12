public class GPTCloneBench  {

public int solution (final int X, final int [] A)  {
	
    Set < Integer > presentPosition = new HashSet < Integer > ();
		
    for (int i = 0;
		 i < A.length;
		 i ++)  {
		
        presentPosition.add (A [i]);
			
        if (presentPosition.size () == X)  {
			
            return i;
				
        
			}
    
		}
    return - 1;
		

	}


}