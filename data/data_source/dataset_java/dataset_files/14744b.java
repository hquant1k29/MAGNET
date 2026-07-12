public class GPTCloneBench  {

public int solution_v3(final int X, final int[] A)  {
	
    BitSet emptyPosition = new BitSet(X);
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        emptyPosition.set(A[i] - 1);
			
        if (emptyPosition.cardinality() == X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}