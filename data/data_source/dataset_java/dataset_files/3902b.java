public class GPTCloneBench  {

  public int solution (int [] A)  {
	
    int[] indices = new int[A.length + 1];
		
    int counter = 0;
		
    for (int i = 0;
		
    i < A.length;
		 ++ i)  {
		
        int value = A [i];
			
        if (value >= indices.length)  {
			
            return NOT_PERMUTATION;
				
        
			}
        if (indices[value] == 0)  {
			
            indices[value]++;
				
            ++ counter;
				
        
			} else  {
			
            return NOT_PERMUTATION;
				
        
			}
    
		}
    return counter == A.length ? PERMUTATION : NOT_PERMUTATION;
		

	}


}