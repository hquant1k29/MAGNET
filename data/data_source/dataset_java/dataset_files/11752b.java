public class GPTCloneBench  {

  public int solution (int X, int [] A)  {
	
    Set < Integer > set = new HashSet < Integer > ();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X)  {
			
            set.add(A[i]);
				
            if (set.size() == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}