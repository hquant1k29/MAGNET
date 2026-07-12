public class GPTCloneBench  {

public int solution (int [] A)  {
	
    HashSet<Integer> set = new HashSet<>();
		
    for (int value: A)  {
		
        if (value > A.length || !set.add(value))  {
			
            return NOT_PERMUTATION;
				
        
			}
    
		}
    return set.size() == A.length ? PERMUTATION : NOT_PERMUTATION;
		

	}


}