public class GPTCloneBench  {

 public int solution (int [] A) {
	
    int sumLeft = A[0], sumRight = Arrays.stream(A).skip(1).sum(), minDiff = Math.abs(sumLeft - sumRight);
		
    for(int i = 1;
		 i < A.length - 1;
		 i++) {
		
        sumLeft += A[i];
			
        sumRight -= A[i];
			
        minDiff = Math.min(minDiff, Math.abs(sumLeft - sumRight));
			
    
		}    
    return minDiff;
		

	}


}