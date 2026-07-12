public class GPTCloneBench  {

 public static int solution (int x, int [] A) {
	
    Set<Integer> visited = new HashSet<Integer>();
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(A[i] <= x) {
			
            visited.add(A[i]);
				
            if(visited.size() == x) {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}