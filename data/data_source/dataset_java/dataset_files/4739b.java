public class GPTCloneBench  {

 public int solution (int [] A)  {
	
    int[] counts = new int[A.length + 1];
		
    int counter = 0;
		
    for (int i = 0;
		
    i < A.length;
		 ++ i)  {
		
        int value = A [i];
			
        if (value >= counts.length)  {
			
            return NOT_PERMUTATION;
				
        
			}
        if (counts[value] == 0)  {
			
            counts[value]++;
				
            ++ counter;
				
        
			} else  {
			
            return NOT_PERMUTATION;
				
        
			}
    
		}
    return counter == A.length ? PERMUTATION : NOT_PERMUTATION;
		

	}


}