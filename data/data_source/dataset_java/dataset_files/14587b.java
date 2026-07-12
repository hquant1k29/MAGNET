public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    BitSet emptyPosition = new BitSet(X);
		
    for (int i=0;
		 i<A.length;
		 i++)  {
		
        emptyPosition.set(A[i]-1);
			
        if (emptyPosition.cardinality() == X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}