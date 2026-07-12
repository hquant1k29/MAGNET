public class GPTCloneBench  {

 public int solution(final int X, final int[] A)  {
	
     BitSet emptyPosition = new BitSet(X);
		
     for (int i = 1;
		 i <= X;
		 i++)  {
		
      emptyPosition.set(i, false);
			
     
		}
     for (int i = 0;
		 i < A.length;
		 i++)  {
		
          emptyPosition.set(A[i], true);
			
          if(emptyPosition.cardinality() == X)  {
			
              return i;
				
          
			}
     
		}
     return -1;
		

	}


}