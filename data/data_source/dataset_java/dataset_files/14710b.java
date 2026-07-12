public class GPTCloneBench  {

 public int solution(int X, int [] A)  {
	
    int numLeaves = 0;
		
    Set<Integer> set = new HashSet<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (set.add(A[i]))  {
			
            numLeaves++;
				
            if (numLeaves == X) return i;
				
        
			}
    
		} 
    return -1;
		

	}


}