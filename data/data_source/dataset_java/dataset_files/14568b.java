public class GPTCloneBench  {

public int solution(int[] A) {
	
    int totalSum = Arrays.stream(A).sum();
		
    int leftSum = 0;
		
    int minDiff = Integer.MAX_VALUE;
		
    for(int i = 0 ;
		 i < A.length - 1 ;
		 i++) {
		
        leftSum += A[i];
			
        totalSum -= A[i];
			
        int diff = Math.abs(leftSum - totalSum);
			
        minDiff = Math.min(minDiff, diff);
			
    
		}
    return minDiff;
		

	}


}