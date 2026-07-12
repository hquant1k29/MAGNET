public class GPTCloneBench  {

public int solution (final int X, final int [] B)  {
	
    Set < Integer > emptyPosition = new HashSet < Integer > ();
		
    for (int i = 1;
		
    i <= X;
		 i ++)  {
		
        emptyPosition.add (i);
			
    
		}
    for (int i = 0;
		
    i < B.length;
		 i ++)  {
		
        emptyPosition.remove (B [i]);
			
        if (emptyPosition.size () == 0)  {
			
            return i;
				
        
			}
    
		}
    return - 1;
		

	}


}