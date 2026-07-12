public class GPTCloneBench  {

  public int solution (int [] A)  {
	
    HashSet<Integer> set = new HashSet<>();
		
    int counter = 0;
		
    for (int i = 0;
		
    i < A.length;
		 ++ i)  {
		
        int value = A [i];
			
        if (value >= A.length + 1)  {
			
            return NOT_PERMUTATION;
				
        
			}
        if (set.contains(value))  {
			
            return NOT_PERMUTATION;
				
        
			} else  {
			
            set.add(value);
				
            ++ counter;
				
        
			}
    
		}
    return counter == A.length ? PERMUTATION : NOT_PERMUTATION;
		

	}


}