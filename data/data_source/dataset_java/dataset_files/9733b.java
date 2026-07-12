public class GPTCloneBench  {

int solution_3 (int X, int [] A)  {
	
    int index = -1;
		
    Set < Integer > leaves = new HashSet < > ();
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        leaves.add (A [i]);
			
        if (leaves.size () == X)  {
			
            if (leaves.contains(X))  {
				
                index = i;
					
            
				}
        
			}
    
		}
    return index;
		

	}


}