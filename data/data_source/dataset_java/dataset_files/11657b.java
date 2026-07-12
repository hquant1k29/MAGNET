public class GPTCloneBench  {

 public int solution(int[] A) {
	
    int totalSum = IntStream.of(A).sum();
		
    int sum = 0;
		
    int minDiff = Integer.MAX_VALUE;
		
    for(int i = 0;
		 i < A.length - 1;
		 i++) {
		
        sum += A[i];
			
        minDiff = Math.min(minDiff,Math.abs(totalSum - 2 * sum));
			
    
		}
    return minDiff;
		

	}


}