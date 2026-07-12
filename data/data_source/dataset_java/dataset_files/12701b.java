public class GPTCloneBench  {

 public int solution(int[] A) {
	
    int[] prefixSums = new int[A.length];
		
    prefixSums[0] = A[0];
		
    for(int i = 1;
		 i < A.length;
		 i++)  {
		
        prefixSums[i] = prefixSums[i-1] + A[i];
			
    
		}
    int minDiff = Integer.MAX_VALUE;
		
    for(int i = 0;
		 i < A.length - 1;
		 i++)  {
		
        int diff = Math.abs(prefixSums[i] - (prefixSums[A.length-1] - prefixSums[i]));
			
        minDiff = Math.min(minDiff,diff);
			
    
		}
    return minDiff;
		

	}


}