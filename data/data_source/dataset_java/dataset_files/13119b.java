public class GPTCloneBench  {

 public int solution(int X, int [] A)  {
	
    int [] isFilled = new int[X];
		
    int missing = X;
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(isFilled[A[i] - 1] == 0) {
			
            isFilled[A[i] - 1] = 1;
				
            missing--;
				
        
			}
        if(missing == 0) return i;
			
    
		}
    return -1;
		

	}


}