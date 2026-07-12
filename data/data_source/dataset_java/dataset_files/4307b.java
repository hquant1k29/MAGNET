public class GPTCloneBench  {

 public int solution (int [] A)  {
	
    boolean[] arr = new boolean[A.length + 1];
		
    int counter = 0;
		
    for (int i = 0;
		
    i < A.length;
		 ++ i)  {
		
        int value = A [i];
			
        if (value >= arr.length)  {
			
            return NOT_PERMUTATION;
				
        
			}
        if (!arr[value])  {
			
            arr[value] = true;
				
            ++ counter;
				
        
			} else  {
			
            return NOT_PERMUTATION;
				
        
			}
    
		}
    return counter == A.length ? PERMUTATION : NOT_PERMUTATION;
		

	}


}