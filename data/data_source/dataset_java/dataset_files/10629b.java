public class GPTCloneBench  {

 public int solution (final int X, final int [] A) {
	
    int result = -1;
		
    byte[] filledPosition = new byte[X+1];
		
    for (int i = 0;
		 i < A.length;
		 i++) {
		
        if (A[i] < X+1)
            filledPosition[A[i]] = 1;
			
        if (checkIfAllTrue(filledPosition))
            result = i;
			
    
		}
    return result;
		

	}


}