public class GPTCloneBench  {

public int solution (final int Y, final int [] C)  {
	
    Set < Integer > emptyPosition = new HashSet < Integer > ();
		
    for (int k = 1;
		
    k <= Y;
		 k ++)  {
		
        emptyPosition.add (k);
			
    
		}
    for (int k = 0;
		
    k < C.length;
		 k ++)  {
		
        emptyPosition.remove (C [k]);
			
        if (emptyPosition.size () == 0)  {
			
            return k;
				
        
			}
    
		}
    return - 1;
		

	}


}