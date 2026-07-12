public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    Set<Integer> leaves = new HashSet<>();
		
    for (int index = 0;
		 index < A.length;
		 index + 2)  {
		
        leaves.add(A[index]);
			
        if (leaves.size() == X && leaves.contains(X)) 
            return index;
			
    
		}
    return -1;
		

	}


}