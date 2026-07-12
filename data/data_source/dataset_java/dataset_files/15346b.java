public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    if (X > A.length)
        return -1;
		
    Set<Integer> jumpPositions = new HashSet<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        jumpPositions.add(A[i]);
			
        if (jumpPositions.size() == X)
            return i;
			
    
		}
    return -1;
		

	}


}