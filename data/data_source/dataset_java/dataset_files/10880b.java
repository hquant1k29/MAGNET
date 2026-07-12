public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    int result = -1;
		
    Set<Integer> leaves = new HashSet<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X)  {
			
            leaves.add(A[i]);
				
            if (leaves.size() == X)
                result = i;
				
        
			}
    
		}
    return result;
		

	}


}