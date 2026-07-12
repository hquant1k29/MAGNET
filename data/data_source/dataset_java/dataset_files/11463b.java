public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] flagArray = new int[X];
		
    int timeElapsed;
		
    int total = 0;
		    for(timeElapsed = 0;
		 timeElapsed < A.length;
		 timeElapsed++) {
		
        if(flagArray[A[timeElapsed]-1] == 0) {
			
            flagArray[A[timeElapsed]-1] = A[timeElapsed];
				
            total += A[timeElapsed];
				
            if(total == (X*(X+1))/2) return timeElapsed;
				
        
			}
    
		}
    return -1;
		

	}


}