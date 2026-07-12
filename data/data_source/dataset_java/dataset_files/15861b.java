public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    int i = 0;
		
    while (i < A.length)  {
		
        Set<Integer> leaves = new HashSet<>();
			
        leaves.add(A[i]);
			
        if (leaves.size() == X && leaves.contains(X)) 
            return i;
			
        i++;
			
    
		}
    return -1;
		

	}


}