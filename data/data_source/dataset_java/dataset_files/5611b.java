public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> leaves = new HashSet<Integer>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X)
            leaves.add(A[i]);
			
        if (leaves.contains(X) && leaves.size() == X)
            return i;
			
    
		}
    return -1;
		

	}


}