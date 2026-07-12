public class GPTCloneBench  {

 public int solution (final int X, final int [] A) {
	
    boolean[] filledPositon = new boolean[X+1];
		
    for (int i = 0;
		 i < A.length;
		 i++) {
		
        if (A[i] <= X)
            filledPositon[A[i]] = true;
			
        if (checkIfAllTrue(filledPositon))
            return i;
			
    
		}
    return -1;
		

	}


}