public class GPTCloneBench  {

  public int solution (final int X, final int [] A)  {
	
    BitSet positionsSet = new BitSet(X+1);
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        positionsSet.set(A[i]);
			
        if (positionsSet.cardinality() == X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}