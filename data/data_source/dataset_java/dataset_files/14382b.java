public class GPTCloneBench  {

 public int solution (final int X, final int [] A)  {
	
    int jumps = X;
		
    boolean [] fallen = new boolean[X+1];
		
    for(int i = 0;
		 i < A.length;
		i++) {
		
        if(!fallen[A[i]]) {
			
            fallen[A[i]] = true;
				
            jumps--;
				
        
			}
        if(jumps == 0) {
			
          return i;
				
        
			}
    
		}
    return -1;
		

	}


}