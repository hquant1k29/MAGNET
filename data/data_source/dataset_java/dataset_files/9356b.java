public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    java.util.Set<Integer> leaves = new java.util.HashSet<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        leaves.add(A[i]);
			
        if (leaves.size() == X && leaves.contains(X)) 
            return i;
			
    
		}
    return -1;
		

	}


}