public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int jumps = -1;
		
    int[] isJump = new int[X+1];
		
    int sum = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && isJump[A[i]] == 0)  {
			
            isJump[A[i]] = 1;
				
            sum++;
				
            if (sum == X) {
				
                return i;
					
            
				}
        
			}
    
		}
    return jumps;
		

	}


}