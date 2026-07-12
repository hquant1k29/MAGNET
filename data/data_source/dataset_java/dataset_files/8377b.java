public class GPTCloneBench  {

 public int solution (final int X, final int [] A)  {
	
    BitSet bits = new BitSet(X);
		
    bits.set(1, X + 1, false);
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        bits.set(A[i]);
			
        if (bits.nextClearBit(1) > X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}