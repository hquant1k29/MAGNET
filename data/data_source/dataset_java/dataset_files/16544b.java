public class GPTCloneBench  {

 public int solution(int[] A) {
	
    int totalSum = 0;
		
    for(int x: A) totalSum += x;
		
    int sum = 0, diff = totalSum;
		
    for(int i = 0;
		 i < A.length - 1;
		 i++) {
		
        sum += A[i];
			
        diff = Math.min(diff, Math.abs(totalSum - 2 * sum));
			
    
		}
    return diff;
		

	}


}