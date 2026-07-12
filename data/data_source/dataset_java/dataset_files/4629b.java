public class GPTCloneBench  {

public int solution (final int X, final int [] A)  {
	
    List < Integer > emptyPosition = new ArrayList < Integer > ();
		
    for (int i = 1;
		
    i <= X;
		 i ++)  {
		
        emptyPosition.add (i);
			
    
		}
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (emptyPosition.contains (A [i]))  {
			
            emptyPosition.remove (A [i]);
				
        
			}
        if (emptyPosition.size () == 0)  {
			
            return i;
				
        
			}
    
		}
    return - 1;
		

	}


}