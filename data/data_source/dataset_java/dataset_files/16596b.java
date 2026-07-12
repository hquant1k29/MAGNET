public class GPTCloneBench  {

 public int solution (final int X, final int [] A) {
	
    int result = -1;
		
    List<Boolean> filledPosition = new ArrayList<>();
		
    for (int i = 0;
		 i < A.length;
		 i++) {
		
        if (A[i] <= X && filledPosition.get(A[i]) == false)
            filledPosition.set(A[i], true);
			
        if (checkIfAllTrue(filledPosition))
            result = i;
			
    
		}
    return result;
		

	}


}