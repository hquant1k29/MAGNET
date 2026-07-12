public class GPTCloneBench  {

 public int solution(int [] A) {
	
    int leftSum = A[0];
		
    int rightSum = Arrays.stream(A).sum() - leftSum;
		
    int minDiff = Math.abs(leftSum-rightSum);
		
    for(int i = 1;
		 i < A.length - 1;
		 i++) {
		
        leftSum += A[i];
			
        rightSum -= A[i];
			
        minDiff = Math.min(minDiff, Math.abs(leftSum - rightSum));
			
    
		}
    return minDiff;
		

	}


}