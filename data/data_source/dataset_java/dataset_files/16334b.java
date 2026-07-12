public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    boolean [] leaves = new boolean[X];
		
    int filledPositions = 0;
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(!leaves[A[i]-1]) {
			
            leaves[A[i]-1] = true;
				
            filledPositions++;
				
            if(filledPositions == X) return i;
				
        
			}
    
		}
    return -1;
		

	}


}