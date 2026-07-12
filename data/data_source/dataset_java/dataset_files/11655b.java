public class GPTCloneBench  {

public int solution(int X, int[] A) {
	
    Set<Integer> path = new HashSet<Integer>();
		
    for(int i = 0;
		 i < A.length;
		 i++) {
		
        if(A[i] <= X) {
			
            path.add(A[i]);
				
        
			}
        if(path.size() == X) {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}