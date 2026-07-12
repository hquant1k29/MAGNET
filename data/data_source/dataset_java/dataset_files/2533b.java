public class GPTCloneBench  {

public int solution (final int X, final int [] B)  {
	
    Set < Integer > emptyPosition = new HashSet < Integer > ();
		
    for (int j = 1;
		
    j <= X;
		 j ++)  {
		
        emptyPosition.add (j);
			
    
		}
    for (int j = 0;
		
    j < B.length;
		 j ++)  {
		
        emptyPosition.remove (B [j]);
			
        if (emptyPosition.size () == 0)  {
			
            return j;
				
        
			}
    
		}
    return - 1;
		

	}


}