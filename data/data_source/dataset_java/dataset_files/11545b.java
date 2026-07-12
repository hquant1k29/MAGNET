public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int result = -1;
		
    BitSet bitset = new BitSet(X);
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] > X) continue;
			
        if (!bitset.get(A[i]))  {
			
            bitset.set(A[i]);
				
            if (bitset.cardinality() == X)  {
				
                result = i;
					
                break;
					
            
				}
        
			}
    
		}
    return result;
		

	}


}