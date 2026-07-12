public class GPTCloneBench  {

 public int solution (final int X, final int [] A) {
	
    int result = -1;
		
    Map<Integer, Boolean> filledPosition = new HashMap<>();
		
    for (int i = 0;
		 i < A.length;
		 i++) {
		
        if (A[i] <= X)
            filledPosition.put(A[i], true);
			
        if (filledPosition.keySet().size() == X)
            result = i;
			
    
		}
    return result;
		

	}


}