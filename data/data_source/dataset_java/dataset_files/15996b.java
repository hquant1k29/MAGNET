public class GPTCloneBench  {

 public int solution(int[] A) {
	
    int total = Arrays.stream(A).sum();
		
    int diff = Integer.MAX_VALUE;
		
    int leftSum = 0, rightSum;
		
    for(int i = 0;
		 i < A.length - 1;
		 i++) {
		
        leftSum += A[i];
			
        rightSum = total - leftSum;
			
        diff = Math.min(diff,Math.abs(rightSum - leftSum));
			
    
		} 
    return diff;
		

	}


}