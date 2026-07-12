public class GPTCloneBench  {

 public int solution (final int X, final int [] A) {
	
    int result = -1;
		
    Set<Integer> filledPosition = new HashSet<>();
		
    for (int i = 0;
		 i < A.length;
		 i++) {
		
        if (A[i] <= X && !filledPosition.contains(A[i]))
            filledPosition.add(A[i]);
			
        if (filledPosition.size() == X)
            result = i;
			
    
		}
    return result;
		

	}


}