public class GPTCloneBench  {

public int solution(int [] A)  {
	
    for(int i=0;
		 i < A.length;
		 i++) {
		
        boolean found = false;
			
        for(int j=i+1;
			 j< A.length;
			 j++) {
			
            if(A[j] == A[i]) {
				
                return NOT_PERMUTATION;
					
            
				}
        
			}
    
		}
    return PERMUTATION;
		

	}


}