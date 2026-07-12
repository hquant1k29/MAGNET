public class GPTCloneBench  {

int solution_4(int X, int [] A)  {
	
    int index = -1;
		
    Set < Integer > leaves = new HashSet < > ();
		
    for (int i = 0;
		
        i < A.length;
		 i ++)  {
		
        leaves.add (A [i]);
			
        if (leaves.contains(X))  {
			
            if (leaves.size () == X)  {
				
                index = i;
					
            
				}
        
			}
    
		}
    return index;
		

	}


}