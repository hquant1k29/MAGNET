public class GPTCloneBench  {

public int solution(int X, int [] A)  {
	
    int[] steps = new int[X+1];
		
    int sum = X * (X + 1) / 2;
		
    for(int i = 0;
		 i < A.length;
		 i++) {
		
        if(steps[A[i]] == 0) {
			
            steps[A[i]] = 1;
				
            sum -= A[i];
				
        
			}
        if(sum == 0) return i;
			
    
		}
    return -1;
		

	}


}