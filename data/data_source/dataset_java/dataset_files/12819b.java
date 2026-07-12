public class GPTCloneBench  {

 public int solution (final int X, final int [] A) {
	
    int result = -1;
		
    boolean[] filledPosition = new boolean[X];
		
    for (int i = 0;
		 i < A.length;
		 i++) {
		
        if (A[i] < X && filledPosition[A[i]] == false) {
			
            filledPosition[A[i]] = true;
				
            if (checkIfAllTrue(filledPosition))
                result = i;
				
        
			}
    
		}
    return result;
		

	}


}