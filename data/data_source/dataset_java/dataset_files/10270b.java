public class GPTCloneBench  {

 public int solution(int[] A) {
	
    int sum = 0, minDiff = Integer.MAX_VALUE;
		
    for(int a:A) sum += a;
		 
    int part1 = 0, part2 = sum;
		
    for(int i = 0;
		 i < A.length - 1;
		 i++) {
		
        part1 += A[i];
			
        part2 -= A[i];
			
        minDiff = Math.min(minDiff, Math.abs(part2 - part1));
			
    
		}
    return minDiff;
		

	}


}