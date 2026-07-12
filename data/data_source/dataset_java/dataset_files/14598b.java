public class GPTCloneBench  {

public int solution(int [] A)  {
	
    BitSet bits = new BitSet(A.length);
		
    for (int i : A)  {
		
        if (i < 1 || i > A.length || bits.get(i-1))  {
			
            return NOT_PERMUTATION;
				
        
			}
        bits.set(i-1);
			
    
		}
    return bits.cardinality() == A.length ? PERMUTATION : NOT_PERMUTATION;
		

	}


}