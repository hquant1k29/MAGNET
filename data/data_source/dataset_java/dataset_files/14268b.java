public class GPTCloneBench  {

 public int solution(final int X, final int [] A)  {
	
      BitSet emptyPosition = new BitSet(X - 1);
		 
      for (int i=0;
		 i < A.length;
		 i++)  {
		 
            emptyPosition.set(A[i] - 1);
			
            if (emptyPosition.cardinality() == X) {
			
                return i;
				
            
			}
      
		}
      return -1;
		

	}


}