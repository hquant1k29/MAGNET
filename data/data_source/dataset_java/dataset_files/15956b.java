public class GPTCloneBench  {

 public int solution (int[] A, int X)  {
	
    Set<Integer> set = new HashSet<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X) {
			
            set.add(A[i]);
				
        
			}
        if (set.size() == X) {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}