public class GPTCloneBench  {

 public static int solution (int x, int [] A) {
	
    Set<Integer> checkedValues = new HashSet<>();
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(A[i] <= x) {
			
            checkedValues.add(A[i]);
				
            if(checkedValues.size() == x) {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}