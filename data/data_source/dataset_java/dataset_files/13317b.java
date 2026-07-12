public class GPTCloneBench  {

 public int solution(int[] A) {
	
    int left = A[0], right = 0;
		
    for(int i = 1 ;
		 i < A.length ;
		 i++) {
		
        right += A[i];
			
    
		}
    int diff = Math.abs(left - right);
		
    for(int i = 1 ;
		 i < A.length - 1 ;
		 i++) {
		
        left += A[i];
			
        right -= A[i];
			
        diff = Math.min(diff, Math.abs(left - right));
			
    
		}
    return diff;
		

	}


}